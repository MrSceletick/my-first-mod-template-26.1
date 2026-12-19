package com.artem.myfirstmod.worldgen;

import com.artem.myfirstmod.MyFirstMod;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;

import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.RarityFilter;
import net.minecraft.world.level.levelgen.placement.HeightRangePlacement;

import java.util.List;

public class BlueCrystalClusterPlacedFeatures {

    public static final ResourceKey<PlacedFeature> BLUE_CRYSTAL_CLUSTER =
            ResourceKey.create(
                    Registries.PLACED_FEATURE,
                    MyFirstMod.id("blue_crystal_cluster")
            );
    public static void configure(BootstrapContext<PlacedFeature> context) {
        Holder<ConfiguredFeature<?, ?>> configuredFeature =
                context.lookup(Registries.CONFIGURED_FEATURE)
                        .getOrThrow(BlueCrystalClusterConfiguredFeatures.BLUE_CRYSTAL_CLUSTER);

        context.register(
                BLUE_CRYSTAL_CLUSTER,
                new PlacedFeature(
                        configuredFeature,
                        List.of(
                                RarityFilter.onAverageOnceEvery(1),
                                InSquarePlacement.spread(),
                                HeightRangePlacement.uniform(
                                        VerticalAnchor.absolute(-50),
                                        VerticalAnchor.absolute(-20)
                                )
                        )
                )
        );
    }
}