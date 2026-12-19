package com.artem.myfirstmod.worldgen;

import com.artem.myfirstmod.MyFirstMod;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public class ModFeatures {

    public static final Feature<NoneFeatureConfiguration> BLUE_CRYSTAL_CLUSTER =
            Registry.register(
                    BuiltInRegistries.FEATURE,
                    MyFirstMod.id("blue_crystal_cluster"),
                    new BlueCrystalClusterFeature()
            );

    public static void initialize() {
    }
}