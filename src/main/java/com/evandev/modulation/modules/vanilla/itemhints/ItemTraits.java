package com.evandev.modulation.modules.vanilla.itemhints;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.InfestedBlock;
import net.minecraft.world.level.block.TrappedChestBlock;
import org.jetbrains.annotations.Nullable;
//? if neoforge {
import net.neoforged.neoforge.common.DataMapHooks;
//?} else {
/*import net.minecraft.world.item.HoneycombItem;
import net.minecraft.world.level.block.WeatheringCopper;
*///?}

public record ItemTraits(Weathering weathering, boolean waxed, @Nullable Block base, boolean infested, boolean trapped) {
    private static final String WAXED_PREFIX = "waxed_";
    private static final int MAX_WEATHERING_STEPS = 16;

    public static ItemTraits resolve(Item item) {
        String itemPath = BuiltInRegistries.ITEM.getKey(item).getPath();
        boolean infested = itemPath.contains("infested");
        boolean trapped = itemPath.contains("trapped");

        if (!(item instanceof BlockItem blockItem)) {
            return new ItemTraits(Weathering.NONE, itemPath.contains("waxed"), null, infested, trapped);
        }

        Block block = blockItem.getBlock();
        infested |= block instanceof InfestedBlock;
        trapped |= block instanceof TrappedChestBlock;

        ResourceLocation blockId = BuiltInRegistries.BLOCK.getKey(block);
        String namespace = blockId.getNamespace();
        String path = blockId.getPath();
        Block current = block;
        boolean waxed = false;

        Block unwaxed = unwaxedOf(block);
        if (unwaxed != null) {
            waxed = true;
            current = unwaxed;
            ResourceLocation unwaxedId = BuiltInRegistries.BLOCK.getKey(unwaxed);
            namespace = unwaxedId.getNamespace();
            path = unwaxedId.getPath();
        } else if (path.startsWith(WAXED_PREFIX)) {
            waxed = true;
            path = path.substring(WAXED_PREFIX.length());
            Block found = lookup(namespace, path);
            if (found == null) found = lookup(ResourceLocation.DEFAULT_NAMESPACE, path);
            if (found != null) {
                current = found;
                namespace = BuiltInRegistries.BLOCK.getKey(found).getNamespace();
            }
        }

        int steps = 0;
        Block previous;
        while (steps < MAX_WEATHERING_STEPS && (previous = previousStageOf(current)) != null && previous != current) {
            current = previous;
            steps++;
        }

        Weathering weathering = Weathering.fromSteps(steps);
        if (steps == 0) {
            weathering = Weathering.fromPathPrefix(path);
            if (weathering != Weathering.NONE) {
                Block found = lookup(namespace, path.substring(weathering.prefix().length()));
                if (found != null) current = found;
            }
        }

        return new ItemTraits(weathering, waxed, current == block ? null : current, infested, trapped);
    }

    @Nullable
    private static Block lookup(String namespace, String path) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(namespace, path);
        return BuiltInRegistries.BLOCK.containsKey(id) ? BuiltInRegistries.BLOCK.get(id) : null;
    }

    @Nullable
    private static Block unwaxedOf(Block block) {
        //? if neoforge {
        return DataMapHooks.getBlockUnwaxed(block);
        //?} else {
        /*return HoneycombItem.WAX_OFF_BY_BLOCK.get().get(block);
        *///?}
    }

    @Nullable
    private static Block previousStageOf(Block block) {
        //? if neoforge {
        return DataMapHooks.getPreviousOxidizedStage(block);
        //?} else {
        /*return WeatheringCopper.PREVIOUS_BY_BLOCK.get().get(block);
        *///?}
    }
}
