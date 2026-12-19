package com.artem.myfirstmod;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class CrystalPickaxe extends Item {

    public CrystalPickaxe(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(
            Level level,
            Player player,
            InteractionHand hand
    ) {
        return InteractionResult.SUCCESS;
    }
    @Override
    public boolean mineBlock(
            ItemStack stack,
            Level level,
            BlockState state,
            BlockPos pos,
            LivingEntity miningEntity
    ) {
        if (!level.isClientSide()) {
            stack.hurtAndBreak(1, miningEntity, InteractionHand.MAIN_HAND);
        }

        return true;
    }
}