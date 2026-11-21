package com.evandev.modulation.client.render;

import com.evandev.modulation.Constants;
import com.evandev.modulation.modules.vanilla.VanillaVisualModule;
import com.evandev.modulation.modules.vanilla.itemhints.ItemHints;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
//? if >=26.1 {
/*import net.minecraft.client.renderer.RenderPipelines;
*///?} else {
import com.mojang.blaze3d.systems.RenderSystem;
//?}

public final class ItemHintOverlayRenderer {
    private static final ResourceLocation WAXED_SPRITE = sprite("slot_waxed_overlay");
    private static final ResourceLocation INFESTED_SPRITE = sprite("slot_infested_overlay");
    private static final ResourceLocation TRAPPED_SPRITE = sprite("slot_redstone_overlay");
    private static final int SIZE = 24;
    private static final int INSET = 3;
    //? if <26.1
    private static final float Z_ABOVE_ITEM = 180.0F;

    public static void render(GuiGraphics guiGraphics, ItemStack stack, int x, int y) {
        if (stack.isEmpty()) return;
        boolean extras = VanillaVisualModule.EXTRA_ITEM_ICON_OVERLAYS.on();
        boolean waxed = VanillaVisualModule.WAXED_ITEM_ICON_OVERLAY.on() && ItemHints.isWaxed(stack);
        boolean infested = extras && ItemHints.isInfested(stack);
        boolean trapped = extras && ItemHints.isTrapped(stack);
        if (!waxed && !infested && !trapped) return;

        //? if <26.1 {
        guiGraphics.pose().pushPose();
        guiGraphics.pose().translate(0.0F, 0.0F, Z_ABOVE_ITEM);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        //?}
        if (waxed) blit(guiGraphics, WAXED_SPRITE, x, y);
        if (infested) blit(guiGraphics, INFESTED_SPRITE, x, y);
        if (trapped) blit(guiGraphics, TRAPPED_SPRITE, x, y);
        //? if <26.1 {
        RenderSystem.disableBlend();
        guiGraphics.pose().popPose();
        //?}
    }

    private static void blit(GuiGraphics guiGraphics, ResourceLocation sprite, int x, int y) {
        //? if >=26.1 {
        /*guiGraphics.blitSprite(RenderPipelines.GUI_TEXTURED, sprite, x - INSET, y - INSET, SIZE, SIZE);
        *///?} else {
        guiGraphics.blitSprite(sprite, x - INSET, y - INSET, SIZE, SIZE);
        //?}
    }

    private static ResourceLocation sprite(String name) {
        return ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "container/" + name);
    }
}
