package com.artem.myfirstmod.worldgen;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.resources.Identifier;

public class ModBiomeGeneration {

    public static void initialize() {
        BiomeModifications.addFeature(
                BiomeSelectors.includeByKey(
                        ResourceKey.create(
                                Registries.BIOME,
                                Identifier.withDefaultNamespace("deep_dark")
                        )
                ),
                GenerationStep.Decoration.UNDERGROUND_DECORATION,
                BlueCrystalClusterPlacedFeatures.BLUE_CRYSTAL_CLUSTER
        );
    }
}