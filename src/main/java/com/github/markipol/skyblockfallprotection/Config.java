package com.github.markipol.skyblockfallprotection;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;


public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
    public static final ModConfigSpec.BooleanValue VOID_WARP = BUILDER
            .comment("Whether to teleport entities from the bottom of the world to the top when falling out of the world")
            .define("voidWarp", true);
    public static final ModConfigSpec.BooleanValue PREVENT_FATAL_FALL_DAMAGE = BUILDER
            .comment("Prevent fatal fall damage, leaving players on half a heart minimum")
            .define("preventFatalFallDamage", true);

    static final ModConfigSpec SPEC = BUILDER.build();


}
