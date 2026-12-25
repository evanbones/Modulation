package com.evandev.modulation.mixin.minecraft.gui.client;

//? if >=26.4 {
/*import com.evandev.modulation.client.ClearButtonHolder;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractRecipeBookScreen.class)
public class AbstractRecipeBookScreenMixin {

    @Inject(method = "init", at = @At("TAIL"))
    private void modulation$addClearButton(CallbackInfo ci) {
        if (this instanceof ClearButtonHolder holder) {
            holder.modulation$addClearButton();
        }
    }
}
*///?}
