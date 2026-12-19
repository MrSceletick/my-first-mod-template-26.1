package com.artem.myfirstmod;

import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.ToolMaterial;

public class CrystalShovel extends ShovelItem {

    public CrystalShovel(Properties properties) {
        super(CrystalToolMaterial.CRYSTAL, 1.0F, -2.8F, properties);
    }
}