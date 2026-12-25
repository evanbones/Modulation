package com.evandev.modulation.mixin.minecraft.visual.client;

import com.evandev.modulation.client.render.ProceduralLava;
import net.minecraft.client.renderer.texture.SpriteLoader;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Map;

@Mixin(TextureAtlas.class)
public abstract class TextureAtlasMixin {

    @Shadow
    @Final
    private ResourceLocation location;

    @Shadow
    private Map<ResourceLocation, TextureAtlasSprite> texturesByName;

    @Shadow
    private int width;

    @Unique
    private ProceduralLava modulation$proceduralLava;

    @SuppressWarnings("deprecation")
    @Inject(method = "upload", at = @At("TAIL"))
    private void modulation$createProceduralLava(SpriteLoader.Preparations preparations, CallbackInfo ci) {
        if (TextureAtlas.LOCATION_BLOCKS.equals(this.location)) {
            this.modulation$proceduralLava = new ProceduralLava((TextureAtlas) (Object) this, this.texturesByName, this.width);
            this.modulation$proceduralLava.tick();
        }
    }

    @Inject(method = "cycleAnimationFrames", at = @At("TAIL"))
    private void modulation$tickProceduralLava(CallbackInfo ci) {
        if (this.modulation$proceduralLava != null) {
            this.modulation$proceduralLava.tick();
        }
    }

    @Inject(method = "clearTextureData", at = @At("HEAD"))
    private void modulation$closeProceduralLava(CallbackInfo ci) {
        if (this.modulation$proceduralLava != null) {
            this.modulation$proceduralLava.close();
            this.modulation$proceduralLava = null;
        }
    }
}
