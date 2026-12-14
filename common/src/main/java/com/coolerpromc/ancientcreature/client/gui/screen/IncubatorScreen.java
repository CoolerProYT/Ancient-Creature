package com.coolerpromc.ancientcreature.client.gui.screen;

import com.coolerpromc.ancientcreature.Constants;
import com.coolerpromc.ancientcreature.menu.custom.IncubatorMenu;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public class IncubatorScreen extends MachineScreen<IncubatorMenu> {
    private static final Identifier TEXTURE = Constants.id("textures/gui/screen/incubator.png");
    private static final Identifier ARROW = Constants.id("container/progress_arrow");

    public IncubatorScreen(IncubatorMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics) {
        super.extractBackground(graphics);
        graphics.blit(GuiPipeline.TEXTURED, TEXTURE, leftPos, topPos, 0, 0, imageWidth, imageHeight, 256, 256);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        super.extractRenderState(graphics);
        graphics.blitSprite(GuiPipeline.TEXTURED, ARROW, 24, 16, 0, 0, leftPos + 77, topPos + 34, menu.getProgressWidth(), 16);
        if (menu.getProgress() > 0) {
            statusLine(graphics, Component.translatable("gui.ancientcreature.time_left", duration(menu.getMaxProgress() - menu.getProgress())), STATUS_COLOR);
        }
    }
}
