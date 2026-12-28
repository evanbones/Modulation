package com.evandev.modulation.client;

//? if <26.1 {
import com.evandev.modulation.Constants;
import com.evandev.modulation.platform.Services;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public final class VoxyLods {

    private static final float BLOCKS_PER_SECTION = 512.0F;

    private static @Nullable Access access = find();

    public static float renderDistance() {
        if (access == null) {
            return 0.0F;
        }

        try {
            Object config = access.config.get(null);
            if (config == null || !(boolean) access.renderingEnabled.invoke(config) || access.renderSystem.invoke(null) == null) {
                return 0.0F;
            }
            return access.sectionRenderDistance.getFloat(config) * BLOCKS_PER_SECTION;
        } catch (ReflectiveOperationException | RuntimeException exception) {
            return fail(exception);
        }
    }

    private static float fail(Exception exception) {
        Constants.LOG.warn("Could not read Voxy's render distance, Improved Fog may show a ring of fog in front of its terrain", exception);
        access = null;
        return 0.0F;
    }

    private static @Nullable Access find() {
        if (!Services.PLATFORM.isModLoaded("voxy")) {
            return null;
        }

        try {
            Class<?> config = Class.forName("me.cortex.voxy.client.config.VoxyConfig");
            Class<?> renderSystem = Class.forName("me.cortex.voxy.client.core.IGetVoxyRenderSystem");
            return new Access(
                    config.getField("CONFIG"),
                    config.getField("sectionRenderDistance"),
                    config.getMethod("isRenderingEnabled"),
                    renderSystem.getMethod("getNullable")
            );
        } catch (ReflectiveOperationException | LinkageError exception) {
            Constants.LOG.warn("Could not find Voxy's render distance, Improved Fog may show a ring of fog in front of its terrain", exception);
            return null;
        }
    }

    private record Access(Field config, Field sectionRenderDistance, Method renderingEnabled, Method renderSystem) {
    }
}
//?}
