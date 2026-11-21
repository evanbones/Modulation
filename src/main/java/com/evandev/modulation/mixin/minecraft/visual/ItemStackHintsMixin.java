package com.evandev.modulation.mixin.minecraft.visual;

import com.evandev.modulation.modules.vanilla.itemhints.ItemHints;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;

@Mixin(ItemStack.class)
public abstract class ItemStackHintsMixin {

    @ModifyReturnValue(method = "getHoverName", at = @At("RETURN"))
    private Component modulation$showBaseVariantName(Component original) {
        return ItemHints.displayName((ItemStack) (Object) this, original);
    }

    @ModifyReturnValue(method = "getTooltipLines", at = @At("RETURN"))
    private List<Component> modulation$addHintLines(List<Component> original) {
        return ItemHints.withTooltipLines((ItemStack) (Object) this, original);
    }
}
