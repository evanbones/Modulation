package com.evandev.modulation.mixin.minecraft.fog.client;

//? if >=26.2 && <26.4 {
/*import com.evandev.modulation.client.DistanceFog;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.resources.ResourceLocation;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
//? if >=26.3 {
/^import com.mojang.renderpearl.api.pipeline.ShaderType;
^///?} else {
import com.mojang.blaze3d.shaders.ShaderType;
//?}

//? if >=26.3 {
/^@Mixin(targets = "net.minecraft.client.renderer.ShaderManager$Configs")
^///?} else {
@Mixin(targets = "net.minecraft.client.renderer.ShaderManager$CompilationCache")
//?}
public abstract class SodiumTerrainShaderSourceMixin {

    //? if >=26.3 {
    /^@Shadow
    public abstract String getShader(ResourceLocation id, ShaderType type);

    @ModifyReturnValue(method = "getShader", at = @At("RETURN"))
    private @Nullable String modulation$patchSodiumTerrain(@Nullable String source, ResourceLocation id, ShaderType type) {
        if (source != null || type != ShaderType.FRAGMENT || !DistanceFog.isSodiumTerrainShader(id)) {
            return source;
        }
        return DistanceFog.sodiumTerrainFragment(this.getShader(DistanceFog.SODIUM_FRAGMENT_SHADER, type));
    }
    ^///?} else {
    @Shadow
    public abstract @Nullable String getShaderSource(ResourceLocation id, ShaderType type);

    @ModifyReturnValue(method = "getShaderSource", at = @At("RETURN"))
    private @Nullable String modulation$patchSodiumTerrain(@Nullable String source, ResourceLocation id, ShaderType type) {
        if (source != null || type != ShaderType.FRAGMENT || !DistanceFog.isSodiumTerrainShader(id)) {
            return source;
        }
        return DistanceFog.sodiumTerrainFragment(this.getShaderSource(DistanceFog.SODIUM_FRAGMENT_SHADER, type));
    }
    //?}
}
*///?}
