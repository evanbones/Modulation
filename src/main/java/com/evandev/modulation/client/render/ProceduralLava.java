package com.evandev.modulation.client.render;

import com.evandev.modulation.mixin.minecraft.accessor.SpriteContentsAccessor;
import com.evandev.modulation.modules.vanilla.VanillaVisualModule;
import com.mojang.blaze3d.platform.NativeImage;
//? if >=26.1
/*import com.mojang.blaze3d.systems.RenderSystem;*/
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ProceduralLava implements AutoCloseable {
    private static final int WARMUP_TICKS = 100;

    private final TextureAtlas atlas;
    private final List<Surface> surfaces = new ArrayList<>();
    private boolean active;

    public ProceduralLava(TextureAtlas atlas, Map<ResourceLocation, TextureAtlasSprite> sprites, int atlasWidth) {
        this.atlas = atlas;
        addSurface(sprites.get(ResourceLocation.withDefaultNamespace("block/lava_still")), atlasWidth, 1, false);
        addSurface(sprites.get(ResourceLocation.withDefaultNamespace("block/lava_flow")), atlasWidth, 2, true);
    }

    private static int packColor(int red, int green, int blue) {
        //? if >=26.1 {
        /*return 0xFF000000 | red << 16 | green << 8 | blue;
        *///?} else {
        return 0xFF000000 | blue << 16 | green << 8 | red;
        //?}
    }

    private static int getPixel(NativeImage image, int x, int y) {
        //? if >=26.1 {
        /*return image.getPixel(x, y);
        *///?} else {
        return image.getPixelRGBA(x, y);
        //?}
    }

    private static void setPixel(NativeImage image, int x, int y, int color) {
        //? if >=26.1 {
        /*image.setPixel(x, y, color);
        *///?} else {
        image.setPixelRGBA(x, y, color);
        //?}
    }

    private static int average(int a, int b, int c, int d) {
        int result = 0xFF000000;
        for (int shift = 0; shift <= 16; shift += 8) {
            int ca = a >> shift & 0xFF;
            int cb = b >> shift & 0xFF;
            int cc = c >> shift & 0xFF;
            int cd = d >> shift & 0xFF;
            result |= (int) Math.sqrt((ca * ca + cb * cb + cc * cc + cd * cd) / 4.0) << shift;
        }
        return result;
    }

    private void addSurface(TextureAtlasSprite sprite, int atlasWidth, int tiles, boolean flowing) {
        if (sprite != null) surfaces.add(new Surface(sprite, atlasWidth, tiles, flowing));
    }

    public void tick() {
        boolean enabled = VanillaVisualModule.PROCEDURAL_LAVA.on();
        if (!enabled && !active) return;

        //? if <26.1
        atlas.bind();
        for (Surface surface : surfaces) {
            if (enabled) {
                surface.animate();
            } else {
                surface.restore();
            }
        }
        active = enabled;
    }

    @Override
    public void close() {
        surfaces.forEach(Surface::close);
        surfaces.clear();
    }

    @FunctionalInterface
    private interface PixelSource {
        int get(int x, int y);
    }

    private static final class Simulation {
        private static final int SIZE = 16;
        private static final int MASK = SIZE - 1;

        private final RandomSource random = RandomSource.create();
        private final boolean flowing;
        private final float[] pressure = new float[SIZE * SIZE];
        private final float[] pressureChange = new float[SIZE * SIZE];
        private float[] heat = new float[SIZE * SIZE];
        private float[] nextHeat = new float[SIZE * SIZE];
        private int ticks;

        private Simulation(boolean flowing) {
            this.flowing = flowing;
        }

        private static int index(int x, int y) {
            return (x & MASK) + (y & MASK) * SIZE;
        }

        private static int wobble(int position) {
            return (int) (Mth.sin(position * Mth.TWO_PI / SIZE) * 1.2F);
        }

        private void step() {
            ticks++;
            for (int x = 0; x < SIZE; x++) {
                for (int y = 0; y < SIZE; y++) {
                    int offsetX = wobble(y);
                    int offsetY = wobble(x);
                    float neighbours = 0.0F;
                    for (int nx = x - 1; nx <= x + 1; nx++) {
                        for (int ny = y - 1; ny <= y + 1; ny++) {
                            neighbours += heat[index(nx + offsetX, ny + offsetY)];
                        }
                    }

                    int cell = index(x, y);
                    float nearbyPressure = pressure[cell] + pressure[index(x + 1, y)]
                            + pressure[index(x + 1, y + 1)] + pressure[index(x, y + 1)];
                    nextHeat[cell] = neighbours / 10.0F + nearbyPressure / 4.0F * 0.8F;
                    pressure[cell] = Math.max(0.0F, pressure[cell] + pressureChange[cell] * 0.01F);
                    pressureChange[cell] -= 0.06F;
                    if (random.nextFloat() < 0.005F) {
                        pressureChange[cell] = 1.5F;
                    }
                }
            }

            float[] previous = heat;
            heat = nextHeat;
            nextHeat = previous;
        }

        private int color(int x, int y) {
            float value = Math.clamp(heat[index(x, flowing ? y - ticks / 3 : y)] * 2.0F, 0.0F, 1.0F);
            return packColor(
                    (int) (value * 100.0F + 155.0F),
                    (int) (value * value * 255.0F),
                    (int) (value * value * value * value * 128.0F)
            );
        }
    }

    private final class Surface {
        private final TextureAtlasSprite sprite;
        private final int padding;
        private final int texels;
        private final Simulation simulation;
        private final int[][] mips;
        private final NativeImage[] images;

        private Surface(TextureAtlasSprite sprite, int atlasWidth, int tiles, boolean flowing) {
            this.sprite = sprite;
            this.padding = Math.round(sprite.getU0() * atlasWidth) - sprite.getX();
            this.texels = tiles * Simulation.SIZE;
            this.simulation = new Simulation(flowing);

            int levels = originalMips().length;
            this.mips = new int[levels][];
            this.images = new NativeImage[levels];
        }

        private NativeImage[] originalMips() {
            return ((SpriteContentsAccessor) sprite.contents()).modulation$getByMipLevel();
        }

        private int width(int level) {
            return sprite.contents().width() >> level;
        }

        private int height(int level) {
            return sprite.contents().height() >> level;
        }

        private boolean hasLevel(int level) {
            return level < images.length && width(level) > 0 && height(level) > 0;
        }

        private void animate() {
            if (simulation.ticks == 0) {
                for (int i = 0; i < WARMUP_TICKS; i++) simulation.step();
            }
            simulation.step();

            for (int level = 0; hasLevel(level); level++) {
                int width = width(level);
                int height = height(level);
                if (mips[level] == null) mips[level] = new int[width * height];
                int[] pixels = mips[level];
                for (int y = 0; y < height; y++) {
                    for (int x = 0; x < width; x++) {
                        pixels[x + y * width] = level == 0
                                ? simulation.color(x * texels / width, y * texels / height)
                                : shrink(mips[level - 1], width(level - 1), x * 2, y * 2);
                    }
                }
                upload(level, (x, y) -> pixels[x + y * width]);
            }
        }

        private int shrink(int[] source, int width, int x, int y) {
            int corner = x + y * width;
            return average(source[corner], source[corner + 1], source[corner + width], source[corner + width + 1]);
        }

        private void restore() {
            NativeImage[] originals = originalMips();
            for (int level = 0; hasLevel(level); level++) {
                NativeImage original = originals[level];
                upload(level, (x, y) -> getPixel(original, x, y));
            }
        }

        private void upload(int level, PixelSource source) {
            int width = width(level);
            int height = height(level);
            int border = padding >> level;
            int paddedWidth = width + border * 2;
            int paddedHeight = height + border * 2;
            if (images[level] == null) images[level] = new NativeImage(paddedWidth, paddedHeight, false);

            NativeImage image = images[level];
            for (int y = 0; y < paddedHeight; y++) {
                for (int x = 0; x < paddedWidth; x++) {
                    setPixel(image, x, y, source.get(Math.clamp(x - border, 0, width - 1), Math.clamp(y - border, 0, height - 1)));
                }
            }

            int atlasX = sprite.getX() >> level;
            int atlasY = sprite.getY() >> level;
            //? if >=26.4 {
            /*image.writeToGpuTexture(RenderSystem.getDevice().createCommandEncoder(), atlas.getTexture().texture(), level, 0, atlasX, atlasY);
            *///?} else if >=26.2 {
            /*RenderSystem.getDevice().createCommandEncoder()
                    .writeToTexture(atlas.getTexture(), image, level, 0, atlasX, atlasY);
            *///?} else if >=26.1 {
            /*RenderSystem.getDevice().createCommandEncoder()
                    .writeToTexture(atlas.getTexture(), image, level, 0, atlasX, atlasY, paddedWidth, paddedHeight, 0, 0);
            *///?} else {
            image.upload(level, atlasX, atlasY, 0, 0, paddedWidth, paddedHeight, images.length > 1, false);
            //?}
        }

        private void close() {
            for (NativeImage image : images) {
                if (image != null) image.close();
            }
        }
    }
}
