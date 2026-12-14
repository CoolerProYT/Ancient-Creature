package com.coolerpromc.ancientcreature.menu.custom;

import net.minecraft.world.inventory.Slot;

import com.coolerpromc.ancientcreature.block.ModBlocks;
import com.coolerpromc.ancientcreature.block.entity.custom.FossilCleaningTableBlockEntity;
import com.coolerpromc.ancientcreature.menu.MachineMenu;
import com.coolerpromc.ancientcreature.menu.ModMenus;
import com.coolerpromc.ancientcreature.menu.slot.ContainerSlot;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.NonNull;

public class FossilCleaningTableMenu extends MachineMenu {
    private final Level level;
    private final BlockPos pos;
    private final ContainerData data;

    public FossilCleaningTableMenu(int containerId, Inventory inventory, BlockPos pos) {
        this(containerId, inventory, inventory.player, (FossilCleaningTableBlockEntity) inventory.player.level().getBlockEntity(pos), new SimpleContainerData(2));
    }

    public FossilCleaningTableMenu(int containerId, Inventory inventory, Player player, FossilCleaningTableBlockEntity blockEntity, ContainerData data) {
        super(ModMenus.FOSSIL_CLEANING_TABLE.get(), containerId);
        this.level = player.level();
        this.pos = blockEntity.getBlockPos();
        this.data = data;

        addDataSlots(data);
        addPlayerInventory(inventory);

        addSlot(new ContainerSlot(blockEntity.getBrushContainer(), 0, 17, 34));
        addSlot(new ContainerSlot(blockEntity.getFossilContainer(), 0, 44, 34));
        beginOutputs();
        addSlot(new ContainerSlot(blockEntity.getOutputContainer(), 0, 116, 34, Slot.Section.RESULT));
        addSlot(new ContainerSlot(blockEntity.getOutputContainer(), 1, 134, 34, Slot.Section.RESULT));
        addUpgradeSlots(blockEntity.getUpgrades());
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(ContainerLevelAccess.create(this.level, this.pos), player, ModBlocks.FOSSIL_CLEANING_TABLE.getBlock());
    }

    public int getProgress(){
        return this.data.get(FossilCleaningTableBlockEntity.DATA_PROGRESS);
    }

    public int getMaxProgress(){
        return this.data.get(FossilCleaningTableBlockEntity.DATA_MAX_PROGRESS);
    }

    public int getProgressWidth(){
        return progressWidth(getProgress(), getMaxProgress(), 24);
    }
}
