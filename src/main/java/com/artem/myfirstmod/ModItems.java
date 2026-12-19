
package com.artem.myfirstmod;

import java.util.function.Function;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.core.component.DataComponents;


public class ModItems {

    public static final Item BLUE_CRYSTAL = register(
            "blue_crystal",
            Item::new,
            new Item.Properties()
    );

    public static final Item CRYSTAL_SWORD = register(
            "crystal_sword",
            CrystalSword::new,
            new Item.Properties().sword(CrystalToolMaterial.CRYSTAL, 5f, -2.0f)
    );

    public static final Item CRYSTAL_PICKAXE = register(
            "crystal_pickaxe",
            CrystalPickaxe::new,
            new Item.Properties().pickaxe(CrystalToolMaterial.CRYSTAL, 1f,-2.8f)
    );

    public static final Item CRYSTAL_AXE = register(
            "crystal_axe",
            CrystalAxe::new,
            new Item.Properties()
    );

    public static final Item CRYSTAL_SHOVEL = register(
            "crystal_shovel",
            CrystalShovel::new,
            new Item.Properties()
    );

    public static final Item CRYSTAL_HOE = register(
            "crystal_hoe",
            CrystalHoe::new,
            new Item.Properties()
    );

    public static <T extends Item> T register(
            String name,
            Function<Item.Properties, T> itemFactory,
            Item.Properties settings
    ) {
        ResourceKey<Item> itemKey = ResourceKey.create(
                Registries.ITEM,
                MyFirstMod.id(name)
        );

        T item = itemFactory.apply(settings.setId(itemKey));

        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }



    public static void initialize() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
                .register(creativeTab -> {
                    creativeTab.accept(BLUE_CRYSTAL);
                });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT)
                .register(creativeTab -> {
                    creativeTab.accept(CRYSTAL_SWORD);
                });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
                .register(creativeTab -> {
                    creativeTab.accept(CRYSTAL_PICKAXE);
                });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
                .register(creativeTab -> {
                    creativeTab.accept(CRYSTAL_AXE);
                });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
                .register(creativeTab -> {
                    creativeTab.accept(CRYSTAL_SHOVEL);
                });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
                .register(creativeTab -> {
                    creativeTab.accept(CRYSTAL_HOE);
                });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.NATURAL_BLOCKS)
                .register(creativeTab -> {
                    creativeTab.accept(ModBlocks.BLUE_CRYSTAL_CLUSTER);
                });

    }


}
