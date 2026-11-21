package com.evandev.modulation.modules.vanilla.itemhints;

import org.jetbrains.annotations.Nullable;

public enum Weathering {
    NONE(null),
    EXPOSED("exposed"),
    WEATHERED("weathered"),
    OXIDIZED("oxidized"),
    UNKNOWN("unknown");

    private static final Weathering[] BY_NAME_PREFIX = {EXPOSED, WEATHERED, OXIDIZED};

    @Nullable
    private final String name;

    Weathering(@Nullable String name) {
        this.name = name;
    }

    public static Weathering fromSteps(int steps) {
        return switch (steps) {
            case 0 -> NONE;
            case 1 -> EXPOSED;
            case 2 -> WEATHERED;
            case 3 -> OXIDIZED;
            default -> UNKNOWN;
        };
    }

    public static Weathering fromPathPrefix(String path) {
        for (Weathering weathering : BY_NAME_PREFIX) {
            if (path.startsWith(weathering.prefix())) return weathering;
        }
        return NONE;
    }

    @Nullable
    public String translationKey() {
        return this.name == null ? null : "tooltip.modulation.weathering." + this.name;
    }

    public String prefix() {
        return this.name + "_";
    }
}
