
package com.artem.myfirstmod;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class ModBlocks {

    public static final Block BLUE_CRYSTAL_CLUSTER =
            registerBlock("blue_crystal_cluster");

    public static final Item BLUE_CRYSTAL_CLUSTER_ITEM =
            registerBlockItem(BLUE_CRYSTAL_CLUSTER, "blue_crystal_cluster");

    private static Block registerBlock(String name) {
        ResourceKey<Block> blockKey = ResourceKey.create(
                Registries.BLOCK,
                MyFirstMod.id(name)
        );

        Block block = new BlueCrystalClusterBlock(
                BlockBehaviour.Properties.of().setId(blockKey)
        );

        return Registry.register(
                BuiltInRegistries.BLOCK,
                blockKey,
                block
        );
    }

    private static Item registerBlockItem(Block block, String name) {
        ResourceKey<Item> itemKey = ResourceKey.create(
                Registries.ITEM,
                MyFirstMod.id(name)
        );

        Item item = new BlockItem(
                block,
                new Item.Properties().setId(itemKey)
        );

        return Registry.register(
                BuiltInRegistries.ITEM,
                itemKey,
                item
        );
    }

    public static void initialize() {
    }
}
