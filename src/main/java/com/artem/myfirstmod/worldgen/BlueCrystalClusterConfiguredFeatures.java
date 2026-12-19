package com.artem.myfirstmod.worldgen;

import com.artem.myfirstmod.MyFirstMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import com.artem.myfirstmod.worldgen.ModFeatures;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
public class BlueCrystalClusterConfiguredFeatures {

    public static final ResourceKey<ConfiguredFeature<?, ?>> BLUE_CRYSTAL_CLUSTER =
            ResourceKey.create(
                    Registries.CONFIGURED_FEATURE,
                    MyFirstMod.id("blue_crystal_cluster")
            );

    public static void configure(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        context.register(
                BLUE_CRYSTAL_CLUSTER,
                new ConfiguredFeature<>(
                        ModFeatures.BLUE_CRYSTAL_CLUSTER,
                        NoneFeatureConfiguration.INSTANCE
                )
        );
    }
}