package com.evandev.modulation.mixin.minecraft.accessor;

//? if <26.1 {
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.server.packs.resources.ResourceProvider;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(GameRenderer.class)
public interface GameRendererInvoker {

    @Invoker("reloadShaders")
    void modulation$reloadShaders(ResourceProvider resourceProvider);
}
//?}
