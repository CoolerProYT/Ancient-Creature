package com.coolerpromc.ancientcreature.item.custom;

import com.coolerpromc.ancientcreature.advancement.CreatureMilestones;
import com.coolerpromc.ancientcreature.data.component.ModDataComponents;
import com.coolerpromc.ancientcreature.data.component.custom.CapturedCreature;
import com.coolerpromc.ancientcreature.entity.custom.AncientCreatureEntity;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

import java.util.function.Consumer;

public class TransportCapsuleItem extends Item {
    public TransportCapsuleItem(Properties properties) {
        super(properties);
    }

    public static @Nullable CapturedCreature captured(ItemStack stack) {
        return stack.get(ModDataComponents.CAPTURED_CREATURE.get());
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity target, InteractionHand hand) {
        if (!(target instanceof AncientCreatureEntity creature) || !creature.isAlive()) {
            return InteractionResult.PASS;
        }
        if (!(player.level() instanceof ServerLevel level)) {
            return InteractionResult.SUCCESS;
        }
        if (captured(stack) != null) {
            return this.refuse(player, Component.translatable("message.ancientcreature.capsule.full"));
        }
        if (!creature.isOwnedBy(player)) {
            return this.refuse(player, Component.translatable("message.ancientcreature.capsule.not_yours", creature.getName()));
        }
        if (creature.isVehicle()) {
            return this.refuse(player, Component.translatable("message.ancientcreature.capsule.ridden", creature.getName()));
        }
        if (creature.isLeashed()) {
            creature.dropLeash();
        }
        creature.stopRiding();
        ItemStack filled = stack.copy();
        filled.set(ModDataComponents.CAPTURED_CREATURE.get(), CapturedCreature.of(creature));
        player.setItemInHand(hand, filled);
        this.effects(level, creature, 1.3F);
        level.gameEvent(player, GameEvent.ENTITY_INTERACT, creature.position());
        creature.discard();
        CreatureMilestones.award(player, CreatureMilestones.CAPTURE);
        return InteractionResult.SUCCESS;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        ItemStack stack = context.getItemInHand();
        CapturedCreature captured = captured(stack);
        if (captured == null) {
            return InteractionResult.PASS;
        }
        if (!(context.getLevel() instanceof ServerLevel level)) {
            return InteractionResult.SUCCESS;
        }
        Player player = context.getPlayer();
        BlockPos clicked = context.getClickedPos();
        BlockPos pos = level.getBlockState(clicked).getCollisionShape(level, clicked).isEmpty() ? clicked : clicked.relative(context.getClickedFace());
        Vec3 at = Vec3.atBottomCenterOf(pos);
        if (!AncientCreatureEntity.hasRoomFor(level, at)) {
            return this.refuse(player, Component.translatable("message.ancientcreature.population_cap"));
        }
        AncientCreatureEntity creature = captured.create(level);
        if (creature == null) {
            return InteractionResult.FAIL;
        }
        creature.snapTo(at, context.getRotation() + 180.0F, 0.0F);
        if (!level.noCollision(creature)) {
            return this.refuse(player, Component.translatable("message.ancientcreature.capsule.no_space", captured.displayName()));
        }
        creature.setCommand(creature.getCommand());
        if (!level.addFreshEntity(creature)) {
            return InteractionResult.FAIL;
        }
        stack.remove(ModDataComponents.CAPTURED_CREATURE.get());
        this.effects(level, creature, 0.9F);
        level.gameEvent(player, GameEvent.ENTITY_PLACE, at);
        return InteractionResult.SUCCESS;
    }

    private InteractionResult refuse(@Nullable Player player, Component why) {
        if (player != null) {
            player.sendOverlayMessage(why);
        }
        return InteractionResult.FAIL;
    }

    private void effects(ServerLevel level, AncientCreatureEntity creature, float pitch) {
        double width = creature.getBbWidth() * 0.4;
        double height = creature.getBbHeight() * 0.4;
        level.sendParticles(ParticleTypes.REVERSE_PORTAL, creature.getX(), creature.getY() + height, creature.getZ(), 40, width, height, width, 0.05);
        level.playSound(null, creature.getX(), creature.getY(), creature.getZ(), SoundEvents.BEACON_POWER_SELECT, SoundSource.PLAYERS, 0.8F, pitch);
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return captured(stack) != null || super.isFoil(stack);
    }

    @Override
    public Component getName(ItemStack stack) {
        CapturedCreature captured = captured(stack);
        return captured == null ? super.getName(stack) : Component.translatable("item.ancientcreature.transport_capsule.filled", captured.displayName());
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag flag) {
        CapturedCreature captured = captured(stack);
        if (captured == null) {
            builder.accept(Component.translatable("tooltip.ancientcreature.transport_capsule.capture").withStyle(ChatFormatting.GRAY));
            return;
        }
        builder.accept(Component.translatable(captured.baby() ? "tooltip.ancientcreature.transport_capsule.baby" : "tooltip.ancientcreature.transport_capsule.adult",
            captured.species().displayName()).withStyle(ChatFormatting.BLUE));
        builder.accept(Component.translatable("tooltip.ancientcreature.transport_capsule.health", Math.round(captured.health()), Math.round(captured.maxHealth())).withStyle(ChatFormatting.GRAY));
        builder.accept(Component.translatable("tooltip.ancientcreature.transport_capsule.release").withStyle(ChatFormatting.GRAY));
    }
}
