package com.evandev.modulation.mixin.minecraft.visual.client;

import com.evandev.modulation.client.render.ItemHintOverlayRenderer;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiGraphics.class)
public abstract class ItemDecorationsMixin {

    //? if >=26.1 {
    /*@Inject(method = "itemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V", at = @At("HEAD"))
    *///?} else {
    @Inject(method = "renderItemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V", at = @At("HEAD"))
    //?}
    private void modulation$drawItemHintOverlays(Font font, ItemStack stack, int x, int y, @Nullable String text, CallbackInfo ci) {
        ItemHintOverlayRenderer.render((GuiGraphics) (Object) this, stack, x, y);
    }
}
