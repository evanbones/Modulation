package com.evandev.modulation.modules.vanilla.itemhints;

import com.evandev.modulation.Constants;
import com.evandev.modulation.modules.vanilla.VanillaVisualModule;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

public final class ItemHints {
    private static final TagKey<Item> WAXED = tag(Constants.MOD_ID, "waxed");
    private static final TagKey<Item> COMMON_WAXED = tag("c", "waxed");
    private static final TagKey<Item> WAXED_BLACKLIST = tag(Constants.MOD_ID, "waxed_blacklist");
    private static final TagKey<Item> INFESTED = tag(Constants.MOD_ID, "infested");
    private static final TagKey<Item> INFESTED_BLACKLIST = tag(Constants.MOD_ID, "infested_blacklist");
    private static final TagKey<Item> TRAPPED = tag(Constants.MOD_ID, "trapped");
    private static final TagKey<Item> TRAPPED_BLACKLIST = tag(Constants.MOD_ID, "trapped_blacklist");

    private static volatile Map<Item, ItemTraits> traits = new ConcurrentHashMap<>();

    public static void invalidate() {
        traits = new ConcurrentHashMap<>();
    }

    public static ItemTraits traits(Item item) {
        return traits.computeIfAbsent(item, ItemTraits::resolve);
    }

    public static boolean isWaxed(ItemStack stack) {
        if (stack.is(WAXED_BLACKLIST)) return false;
        return traits(stack.getItem()).waxed() || stack.is(WAXED) || stack.is(COMMON_WAXED);
    }

    public static boolean isInfested(ItemStack stack) {
        if (stack.is(INFESTED_BLACKLIST)) return false;
        return traits(stack.getItem()).infested() || stack.is(INFESTED);
    }

    public static boolean isTrapped(ItemStack stack) {
        if (stack.is(TRAPPED_BLACKLIST)) return false;
        return traits(stack.getItem()).trapped() || stack.is(TRAPPED);
    }

    public static Component displayName(ItemStack stack, Component original) {
        if (!VanillaVisualModule.BETTER_COPPER_TOOLTIPS.on() || stack.isEmpty() || stack.has(DataComponents.CUSTOM_NAME)) {
            return original;
        }
        Item item = stack.getItem();
        Block base = traits(item).base();
        if (base == null || !Objects.equals(stack.get(DataComponents.ITEM_NAME), item.components().get(DataComponents.ITEM_NAME))) {
            return original;
        }
        return base.getName();
    }

    public static List<Component> withTooltipLines(ItemStack stack, List<Component> lines) {
        if (lines.isEmpty() || stack.isEmpty()) return lines;

        List<Component> extra = new ArrayList<>(4);
        if (VanillaVisualModule.BETTER_COPPER_TOOLTIPS.on()) {
            String weatheringKey = traits(stack.getItem()).weathering().translationKey();
            if (weatheringKey != null) extra.add(Component.translatable(weatheringKey).withStyle(ChatFormatting.GRAY));
            if (isWaxed(stack)) extra.add(Component.translatable("tooltip.modulation.waxed").withStyle(ChatFormatting.GOLD));
        }
        if (VanillaVisualModule.EXTRA_ITEM_ICON_OVERLAYS.on()) {
            if (isInfested(stack)) extra.add(Component.translatable("tag.item.modulation.infested").withStyle(ChatFormatting.GRAY));
            if (isTrapped(stack)) extra.add(Component.translatable("tag.item.modulation.trapped").withStyle(ChatFormatting.GRAY));
        }
        if (extra.isEmpty()) return lines;

        List<Component> result = new ArrayList<>(lines.size() + extra.size());
        result.add(lines.get(0));
        result.addAll(extra);
        result.addAll(lines.subList(1, lines.size()));
        return result;
    }

    private static TagKey<Item> tag(String namespace, String path) {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(namespace, path));
    }
}
