package com.artem.myfirstmod;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;

public class CrystalToolMaterial {

    public static final TagKey<Item> CRYSTAL_REPAIRS =
            TagKey.create(
                    Registries.ITEM,
                    Identifier.fromNamespaceAndPath(
                            "myfirstmod",
                            "crystal_repairs"
                    )
            );

    public static final ToolMaterial CRYSTAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
            484,
            12.0F,
            0.0F,
            22,
            CRYSTAL_REPAIRS
    );
}