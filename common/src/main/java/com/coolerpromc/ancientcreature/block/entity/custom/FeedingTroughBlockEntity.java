package com.coolerpromc.ancientcreature.block.entity.custom;

import com.coolerpromc.ancientcreature.block.ModBlocks;
import com.coolerpromc.ancientcreature.block.custom.FeedingTroughBlock;
import com.coolerpromc.ancientcreature.block.entity.ModBlockEntities;
import com.coolerpromc.ancientcreature.species.SpeciesDefinition;
import com.coolerpromc.ancientcreature.species.SpeciesDietProperties;
import com.coolerpromc.ancientcreature.species.SpeciesManager;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public class FeedingTroughBlockEntity extends BaseContainerBlockEntity {
    public static final int SLOTS = 9;

    private NonNullList<ItemStack> items = NonNullList.withSize(SLOTS, ItemStack.EMPTY);

    public FeedingTroughBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.FEEDING_TROUGH.get(), pos, state);
    }

    public static boolean isFeed(ItemStack stack) {
        if (stack.isEmpty()) {
            return false;
        }
        SpeciesManager species = SpeciesManager.SERVER.isEmpty() ? SpeciesManager.CLIENT : SpeciesManager.SERVER;
        for (SpeciesDefinition definition : species.values()) {
            if (definition.diet().test(stack)) {
                return true;
            }
        }
        return false;
    }

    public boolean hasFoodFor(SpeciesDietProperties diet) {
        for (ItemStack stack : this.items) {
            if (diet.test(stack)) {
                return true;
            }
        }
        return false;
    }

    public ItemStack takeFoodFor(SpeciesDietProperties diet) {
        for (int slot = 0; slot < this.items.size(); slot++) {
            if (diet.test(this.items.get(slot))) {
                return this.removeItem(slot, 1);
            }
        }
        return ItemStack.EMPTY;
    }

    public ItemStack insert(ItemStack stack) {
        for (int slot = 0; slot < this.items.size() && !stack.isEmpty(); slot++) {
            ItemStack present = this.items.get(slot);
            if (ItemStack.isSameItemSameComponents(present, stack)) {
                int moved = Math.min(stack.getCount(), present.getMaxStackSize() - present.getCount());
                if (moved > 0) {
                    present.grow(moved);
                    stack.shrink(moved);
                }
            }
        }
        for (int slot = 0; slot < this.items.size() && !stack.isEmpty(); slot++) {
            if (this.items.get(slot).isEmpty()) {
                this.items.set(slot, stack.split(stack.getMaxStackSize()));
            }
        }
        this.setChanged();
        return stack;
    }

    @Override
    public boolean canPlaceItem(int slot, ItemStack stack) {
        return isFeed(stack);
    }

    @Override
    public void setChanged() {
        super.setChanged();
        if (this.level == null || this.level.isClientSide() || this.isRemoved()) {
            return;
        }
        BlockState state = this.level.getBlockState(this.worldPosition);
        if (state.is(ModBlocks.FEEDING_TROUGH.getBlock()) && state.getValue(FeedingTroughBlock.FILL) != this.fillLevel()) {
            this.level.setBlock(this.worldPosition, state.setValue(FeedingTroughBlock.FILL, this.fillLevel()), Block.UPDATE_ALL);
        }
    }

    private int fillLevel() {
        float fullness = 0.0F;
        for (ItemStack stack : this.items) {
            fullness += stack.isEmpty() ? 0.0F : (float) stack.getCount() / stack.getMaxStackSize();
        }
        return fullness <= 0.0F ? 0 : Math.min(FeedingTroughBlock.MAX_FILL, 1 + (int) (fullness * FeedingTroughBlock.MAX_FILL / SLOTS));
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        ContainerHelper.saveAllItems(output, this.items);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        this.items = NonNullList.withSize(SLOTS, ItemStack.EMPTY);
        ContainerHelper.loadAllItems(input, this.items);
    }

    @Override
    public int getContainerSize() {
        return SLOTS;
    }

    @Override
    protected NonNullList<ItemStack> getItems() {
        return this.items;
    }

    @Override
    protected void setItems(NonNullList<ItemStack> items) {
        this.items = items;
    }

    @Override
    protected Component getDefaultName() {
        return Component.translatable("block.ancientcreature.feeding_trough");
    }

    @Override
    protected AbstractContainerMenu createMenu(int containerId, Inventory inventory) {
        return new ChestMenu(MenuType.GENERIC_9x1, containerId, inventory, this, 1);
    }
}
