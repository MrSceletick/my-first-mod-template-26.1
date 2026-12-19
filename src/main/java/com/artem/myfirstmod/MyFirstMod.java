package com.artem.myfirstmod;

import com.artem.myfirstmod.worldgen.ModFeatures;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import com.artem.myfirstmod.worldgen.ModBiomeGeneration;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MyFirstMod implements ModInitializer {
	public static final String MOD_ID = "myfirstmod";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.initialize();
		ModBlocks.initialize();
		ModFeatures.initialize();
		ModBiomeGeneration.initialize();


		LOGGER.info("My First Mod loaded!");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}