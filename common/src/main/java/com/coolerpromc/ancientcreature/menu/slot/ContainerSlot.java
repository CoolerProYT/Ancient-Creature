package com.coolerpromc.ancientcreature.menu.slot;

import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class ContainerSlot extends Slot {
    public ContainerSlot(Container container, int slot, int x, int y) {
        this(container, slot, x, y, Slot.Section.INPUT);
    }

    public ContainerSlot(Container container, int slot, int x, int y, Slot.Section section) {
        super(container, slot, x, y, section);
    }

    @Override
    public boolean mayPlace(ItemStack itemStack) {
        return container.canPlaceItem(getContainerSlot(), itemStack);
    }
}
