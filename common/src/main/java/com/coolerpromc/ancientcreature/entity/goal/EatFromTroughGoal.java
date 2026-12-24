package com.coolerpromc.ancientcreature.entity.goal;

import com.coolerpromc.ancientcreature.block.entity.custom.FeedingTroughBlockEntity;
import com.coolerpromc.ancientcreature.config.ModCommonConfig;
import com.coolerpromc.ancientcreature.entity.custom.AncientCreatureEntity;
import com.coolerpromc.ancientcreature.entity.custom.CreatureCommand;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.AABB;
import org.jspecify.annotations.Nullable;

import java.util.EnumSet;

public class EatFromTroughGoal extends Goal {
    private static final int SEARCH_INTERVAL = 80;
    private static final int GIVE_UP_AFTER = 400;
    private static final int RETRY_AFTER_FAILURE = 600;
    private static final int TICKS_PER_BITE = 25;
    private static final double REACH = 1.25;

    private final AncientCreatureEntity creature;
    private @Nullable BlockPos trough;
    private int nextSearch;
    private int travelTicks;
    private int biteTicks;

    public EatFromTroughGoal(AncientCreatureEntity creature) {
        this.creature = creature;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    private boolean isFree() {
        return this.creature.getTarget() == null && !this.creature.isVehicle() && !this.creature.isLeashed()
            && this.creature.getCommand() == CreatureCommand.ROAM;
    }

    @Override
    public boolean canUse() {
        if (this.creature.tickCount < this.nextSearch || !this.isFree() || this.creature.hungerProperties().isSatedAt(this.creature.getHunger())) {
            return false;
        }
        this.nextSearch = this.creature.tickCount + SEARCH_INTERVAL + this.creature.getRandom().nextInt(20);
        this.trough = this.findTrough();
        return this.trough != null;
    }

    @Override
    public boolean canContinueToUse() {
        return this.trough != null && this.travelTicks < GIVE_UP_AFTER && this.isFree()
            && this.creature.getHunger() + this.creature.hungerProperties().foodValue() * 0.5F < this.creature.hungerProperties().max()
            && this.troughAt(this.trough) != null;
    }

    @Override
    public void start() {
        this.travelTicks = 0;
        this.biteTicks = 0;
        this.walk();
    }

    @Override
    public void stop() {
        if (this.travelTicks >= GIVE_UP_AFTER) {
            this.nextSearch = this.creature.tickCount + RETRY_AFTER_FAILURE;
        }
        this.trough = null;
        this.creature.getNavigation().stop();
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void tick() {
        BlockPos pos = this.trough;
        if (pos == null) {
            return;
        }
        this.creature.getLookControl().setLookAt(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 20.0F, this.creature.getMaxHeadXRot());
        if (!this.creature.getBoundingBox().inflate(REACH).intersects(new AABB(pos))) {
            if (++this.travelTicks % 20 == 0 && this.creature.getNavigation().isDone()) {
                this.walk();
            }
            return;
        }
        this.travelTicks = 0;
        this.creature.getNavigation().stop();
        if (this.biteTicks++ % TICKS_PER_BITE == 0) {
            this.bite(pos);
        }
    }

    private void walk() {
        if (this.trough != null) {
            this.creature.getNavigation().moveTo(this.trough.getX() + 0.5, this.trough.getY() + 0.5, this.trough.getZ() + 0.5, 1.0);
        }
    }

    private void bite(BlockPos pos) {
        FeedingTroughBlockEntity block = this.troughAt(pos);
        ItemStack eaten = block == null ? ItemStack.EMPTY : block.takeFoodFor(this.creature.diet());
        if (eaten.isEmpty() || !(this.creature.level() instanceof ServerLevel level)) {
            return;
        }
        this.creature.feed(this.creature.hungerProperties().foodValue());
        level.sendParticles(new ItemParticleOption(ParticleTypes.ITEM, eaten.getItem()), pos.getX() + 0.5, pos.getY() + 0.7, pos.getZ() + 0.5, 6, 0.2, 0.1, 0.2, 0.03);
        this.creature.playSound(SoundEvents.GENERIC_EAT.value(), 0.7F, 0.7F + this.creature.getRandom().nextFloat() * 0.2F);
    }

    private @Nullable FeedingTroughBlockEntity troughAt(BlockPos pos) {
        return this.creature.level().getBlockEntity(pos) instanceof FeedingTroughBlockEntity trough && trough.hasFoodFor(this.creature.diet()) ? trough : null;
    }

    private @Nullable BlockPos findTrough() {
        int range = ModCommonConfig.CONFIG.troughRange.get();
        if (range <= 0 || !(this.creature.level() instanceof ServerLevel level)) {
            return null;
        }
        BlockPos origin = this.creature.blockPosition();
        BlockPos best = null;
        double bestDistance = (double) range * range;
        for (int cx = SectionPos.blockToSectionCoord(origin.getX() - range); cx <= SectionPos.blockToSectionCoord(origin.getX() + range); cx++) {
            for (int cz = SectionPos.blockToSectionCoord(origin.getZ() - range); cz <= SectionPos.blockToSectionCoord(origin.getZ() + range); cz++) {
                LevelChunk chunk = level.getChunkSource().getChunkNow(cx, cz);
                if (chunk == null) {
                    continue;
                }
                for (BlockEntity blockEntity : chunk.getBlockEntities().values()) {
                    if (!(blockEntity instanceof FeedingTroughBlockEntity candidate) || !candidate.hasFoodFor(this.creature.diet())) {
                        continue;
                    }
                    BlockPos pos = candidate.getBlockPos();
                    double distance = pos.distSqr(origin);
                    if (distance <= bestDistance && this.creature.isWithinHome(pos) && this.canReachMedium(pos)) {
                        best = pos;
                        bestDistance = distance;
                    }
                }
            }
        }
        return best;
    }

    private boolean canReachMedium(BlockPos pos) {
        return !this.creature.speciesCategory().isAquatic() || !this.creature.level().getFluidState(pos).isEmpty();
    }
}
