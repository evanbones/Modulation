package com.evandev.modulation.mixin.minecraft.gui.client;

//? if >=26.4 {
/*import com.evandev.modulation.modules.vanilla.VanillaGuiModule;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Slice;

@Mixin(Minecraft.class)
public class MinecraftInventoryMixin {

    @WrapOperation(
            method = "handleKeybinds",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;hasInfiniteMaterials()Z"),
            slice = @Slice(
                    from = @At(value = "INVOKE", target = "Lnet/minecraft/client/tutorial/Tutorial;onOpenInventory()V"),
                    to = @At(value = "NEW", target = "net/minecraft/client/gui/screens/inventory/InventoryScreen")
            )
    )
    private boolean modulation$openSurvivalInventory(LocalPlayer player, Operation<Boolean> original) {
        return !VanillaGuiModule.DISABLE_CREATIVE_INVENTORY.on() && original.call(player);
    }
}
*///?}
