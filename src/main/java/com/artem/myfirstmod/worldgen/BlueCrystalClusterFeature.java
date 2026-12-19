package com.artem.myfirstmod.worldgen;

import com.artem.myfirstmod.BlueCrystalClusterBlock;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import com.artem.myfirstmod.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;

public class BlueCrystalClusterFeature extends Feature<NoneFeatureConfiguration> {

    public BlueCrystalClusterFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        System.out.println("BLUE CRYSTAL FEATURE CALLED!");
        var level = context.level();
        var origin = context.origin();

        for (int x = -1; x <= 1; x++) {
            for (int y = -1; y <= 1; y++) {
                for (int z = -1; z <= 1; z++) {

                    BlockPos targetPos = origin.offset(x, y, z);

                    if (!level.isEmptyBlock(targetPos)) {
                        continue;
                    }

                    for (Direction direction : Direction.values()) {

                        // Не размещаем кристалл на полу
                        if (direction == Direction.UP) {
                            continue;
                        }

                        BlockState state = ModBlocks.BLUE_CRYSTAL_CLUSTER
                                .defaultBlockState()
                                .setValue(BlueCrystalClusterBlock.FACING, direction);

                        if (state.canSurvive(level, targetPos)) {
                            level.setBlock(targetPos, state, 2);
                            return true;
                        }
                    }
                }
            }
        }

        return false;
    }
}