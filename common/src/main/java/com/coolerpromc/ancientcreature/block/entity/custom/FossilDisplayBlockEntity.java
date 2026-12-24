package com.coolerpromc.ancientcreature.block.entity.custom;

import com.coolerpromc.ancientcreature.Constants;
import com.coolerpromc.ancientcreature.advancement.CreatureMilestones;
import com.coolerpromc.ancientcreature.block.entity.ModBlockEntities;
import com.coolerpromc.ancientcreature.data.component.ModDataComponents;
import com.coolerpromc.ancientcreature.data.component.custom.FossilData;
import com.coolerpromc.ancientcreature.entity.Species;
import com.coolerpromc.ancientcreature.item.FossilPart;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Prediction;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jspecify.annotations.Nullable;

public class FossilDisplayBlockEntity extends BlockEntity {
    public enum Section {
        VERTEBRA(FossilPart.VERTEBRA),
        RIB(FossilPart.RIB),
        LIMB(FossilPart.LIMB),
        SKULL(FossilPart.SKULL);

        private final ResourceKey<FossilPart> part;

        Section(ResourceKey<FossilPart> part) {
            this.part = part;
        }

        public Component displayName() {
            return Component.translatable("fossilPart.ancientcreature." + this.part.identifier().getPath());
        }

        static @Nullable Section of(Holder<FossilPart> part) {
            for (Section section : values()) {
                if (part.is(section.part)) {
                    return section;
                }
            }
            return null;
        }
    }

    private static final Section[] SECTIONS = Section.values();
    private static final float[] SIZES = {1.0F, 0.5F, 0.25F};

    private final NonNullList<ItemStack> fossils = NonNullList.withSize(SECTIONS.length, ItemStack.EMPTY);
    private int size;

    public FossilDisplayBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.FOSSIL_DISPLAY.get(), pos, state);
    }

    public boolean has(Section section) {
        return !this.fossils.get(section.ordinal()).isEmpty();
    }

    public float scale() {
        return SIZES[this.size];
    }

    public int count() {
        int count = 0;
        for (ItemStack fossil : this.fossils) {
            count += fossil.isEmpty() ? 0 : 1;
        }
        return count;
    }

    public int comparatorSignal() {
        return this.count() * 15 / SECTIONS.length;
    }

    public @Nullable Species getSpecies() {
        for (ItemStack fossil : this.fossils) {
            FossilData data = fossil.get(ModDataComponents.FOSSIL_DATA.get());
            if (data != null) {
                return data.species();
            }
        }
        return null;
    }

    public void addFossil(ItemStack held, Player player) {
        FossilData data = held.getOrDefault(ModDataComponents.FOSSIL_DATA.get(), FossilData.EMPTY);
        if (data.isDirty() || !data.identified()) {
            player.sendOverlayMessage(Component.translatable("message.ancientcreature.display.not_ready"));
            return;
        }
        Section section = Section.of(data.fossilPart());
        if (section == null) {
            player.sendOverlayMessage(Component.translatable("message.ancientcreature.display.wrong_part"));
            return;
        }
        Species species = this.getSpecies();
        if (species != null && !species.equals(data.species())) {
            player.sendOverlayMessage(Component.translatable("message.ancientcreature.display.wrong_species", species.displayName()));
            return;
        }
        if (this.has(section)) {
            player.sendOverlayMessage(Component.translatable("message.ancientcreature.display.has_part", section.displayName()));
            return;
        }
        this.fossils.set(section.ordinal(), held.copyWithCount(1));
        held.consume(1, player);
        this.changed();
        boolean complete = this.count() == SECTIONS.length;
        if (this.level != null) {
            this.level.playSound(null, this.worldPosition, SoundEvents.ITEM_FRAME_ADD_ITEM, SoundSource.BLOCKS, 1.0F, 1.0F);
            if (complete) {
                this.level.playSound(null, this.worldPosition, SoundEvents.PLAYER_LEVELUP, SoundSource.BLOCKS, 0.6F, 1.2F);
            }
        }
        if (complete) {
            CreatureMilestones.award(player, CreatureMilestones.SKELETON);
        }
        player.sendOverlayMessage(this.status());
    }

    public void takeFossil(Player player) {
        for (int i = SECTIONS.length - 1; i >= 0; i--) {
            ItemStack fossil = this.fossils.get(i);
            if (!fossil.isEmpty()) {
                this.fossils.set(i, ItemStack.EMPTY);
                player.getInventory().placeItemBackInInventory(fossil, Prediction.SERVER_ONLY);
                this.changed();
                if (this.level != null) {
                    this.level.playSound(null, this.worldPosition, SoundEvents.ITEM_FRAME_REMOVE_ITEM, SoundSource.BLOCKS, 0.8F, 1.0F);
                }
                break;
            }
        }
        player.sendOverlayMessage(this.status());
    }

    public void cycleSize(Player player) {
        if (this.count() == 0) {
            player.sendOverlayMessage(this.status());
            return;
        }
        this.size = (this.size + 1) % SIZES.length;
        this.changed();
        player.sendOverlayMessage(Component.translatable("message.ancientcreature.display.size", Math.round(this.scale() * 100.0F)));
    }

    private Component status() {
        Species species = this.getSpecies();
        if (species == null) {
            return Component.translatable("message.ancientcreature.display.empty");
        }
        MutableComponent missing = Component.empty();
        for (Section section : SECTIONS) {
            if (!this.has(section)) {
                if (!missing.getSiblings().isEmpty()) {
                    missing.append(", ");
                }
                missing.append(section.displayName());
            }
        }
        return missing.getSiblings().isEmpty()
            ? Component.translatable("message.ancientcreature.display.complete", species.displayName())
            : Component.translatable("message.ancientcreature.display.missing", species.displayName(), missing);
    }

    private void changed() {
        this.setChanged();
        if (this.level != null) {
            this.level.sendBlockUpdated(this.worldPosition, this.getBlockState(), this.getBlockState(), Block.UPDATE_ALL);
        }
    }

    @Override
    public void preRemoveSideEffects(BlockPos pos, BlockState state) {
        if (this.level != null) {
            Containers.dropContents(this.level, pos, this.fossils);
        }
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        ContainerHelper.saveAllItems(output, this.fossils);
        output.putInt("size", this.size);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        this.fossils.clear();
        ContainerHelper.loadAllItems(input, this.fossils);
        this.size = Math.floorMod(input.getIntOr("size", 0), SIZES.length);
    }

    @Override
    public CompoundTag getUpdateTag(HolderGetter.Provider registries) {
        try (ProblemReporter.ScopedCollector reporter = new ProblemReporter.ScopedCollector(this.problemPath(), Constants.LOG)) {
            TagValueOutput output = TagValueOutput.createWithContext(reporter, registries);
            this.saveAdditional(output);
            return output.buildResult();
        }
    }

    @Override
    public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
}
