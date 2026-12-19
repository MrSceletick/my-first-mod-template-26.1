package com.artem.myfirstmod.datagen;

import com.artem.myfirstmod.worldgen.BlueCrystalClusterConfiguredFeatures;
import com.artem.myfirstmod.worldgen.BlueCrystalClusterPlacedFeatures;
import com.artem.myfirstmod.worldgen.MyFirstModWorldgenProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;

public class MyFirstModDataGenerator implements DataGeneratorEntrypoint {

    @Override
    public void onInitializeDataGenerator(FabricDataGenerator generator) {
        FabricDataGenerator.Pack pack = generator.createPack();
        pack.addProvider(MyFirstModWorldgenProvider::new);
    }

    @Override
    public void buildRegistry(RegistrySetBuilder registryBuilder) {
        registryBuilder.add(
                Registries.CONFIGURED_FEATURE,
                BlueCrystalClusterConfiguredFeatures::configure
        );

        registryBuilder.add(
                Registries.PLACED_FEATURE,
                BlueCrystalClusterPlacedFeatures::configure
        );
    }
}