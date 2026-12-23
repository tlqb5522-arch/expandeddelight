package ianm1647.expandeddelight.client;

import ianm1647.expandeddelight.ExpandedDelight;
import ianm1647.expandeddelight.common.menu.JuicerMenu;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

// Giao diện Máy ép (không có sổ công thức).
public class JuicerScreen extends AbstractContainerScreen<JuicerMenu> {
    private static final Identifier BACKGROUND = ExpandedDelight.loc("textures/gui/juicer.png");
    private static final int ARROW_X = 71;
    private static final int ARROW_Y = 25;
    private static final int ARROW_H = 17;

    public JuicerScreen(JuicerMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @Override
    protected void init() {
        super.init();
        this.titleLabelX = (this.imageWidth - this.font.width(this.title)) / 2;
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics){
        final int mouseX = graphics.mouseX();
        final int mouseY = graphics.mouseY();
        final float partialTick = graphics.partialTicks();
        super.extractBackground(graphics);
        graphics.blit(net.minecraft.client.gui.GuiPipeline.TEXTURED, BACKGROUND, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, 256, 256);
        int progress = this.menu.getCookProgressionScaled();
        graphics.blit(net.minecraft.client.gui.GuiPipeline.TEXTURED, BACKGROUND, this.leftPos + ARROW_X, this.topPos + ARROW_Y, 176, 15, progress + 1, ARROW_H, 256, 256);
    }
}
