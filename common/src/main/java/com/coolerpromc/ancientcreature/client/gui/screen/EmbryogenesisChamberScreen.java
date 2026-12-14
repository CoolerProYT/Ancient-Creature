package com.coolerpromc.ancientcreature.client.gui.screen;

import com.coolerpromc.ancientcreature.Constants;
import com.coolerpromc.ancientcreature.menu.custom.EmbryogenesisChamberMenu;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class EmbryogenesisChamberScreen extends MachineScreen<EmbryogenesisChamberMenu> {
    public static final Identifier TEXTURE = Constants.id("textures/gui/screen/embryogenesis_chamber.png");
    public static final Identifier ARROW = Constants.id("container/progress_arrow");

    public EmbryogenesisChamberScreen(EmbryogenesisChamberMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics) {
        super.extractBackground(graphics);
        graphics.blit(GuiPipeline.TEXTURED, TEXTURE, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, 256, 256);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        super.extractRenderState(graphics);
        graphics.blitSprite(GuiPipeline.TEXTURED, ARROW, 24, 16, 0, 0, this.leftPos + 93, this.topPos + 34, this.menu.getProgressWidth(), 16);
    }

    @Override
    protected void updateSlotWidgets() {
        List<SlotWidget> widgets = new ArrayList<>();
        for (Slot slot : this.menu.slots) {
            widgets.add(new SlotWidget(slot, this.minecraft, this.imageWidth, this.leftPos, this.topPos,
                SlotWidget.defaultTooltipWithCustomEmpty(this.minecraft, this::emptySlotTooltip)));
        }
        this.setSlotWidgets(widgets);
    }

    private @Nullable Tooltip emptySlotTooltip(Slot slot) {
        return slot == this.menu.getDonorSlot() ? Tooltip.create(Component.translatable("gui.ancientcreature.donor_slot")) : null;
    }
}
