
package com.artem.myfirstmod;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.Shapes;

public class BlueCrystalClusterBlock extends Block {

    public static final Property<Direction> FACING =
            BlockStateProperties.FACING;

    public BlueCrystalClusterBlock(Properties properties) {
        super(properties);

        registerDefaultState(
                defaultBlockState().setValue(FACING, Direction.UP)
        );
    }

    private static final VoxelShape SHAPE = Block.box(
            5, 0, 5,
            11, 12, 11
    );

    @Override
    protected VoxelShape getShape(
            BlockState state,
            net.minecraft.world.level.BlockGetter level,
            BlockPos pos,
            CollisionContext context
    ) {
        Direction direction = state.getValue(FACING);

        return switch (direction) {
            case UP -> Block.box(5, 0, 5, 11, 12, 11);
            case DOWN -> Block.box(5, 4, 5, 11, 16, 11);
            case NORTH -> Block.box(5, 5, 4, 11, 11, 16);
            case SOUTH -> Block.box(5, 5, 0, 11, 11, 12);
            case EAST -> Block.box(0, 5, 5, 12, 11, 11);
            case WEST -> Block.box(4, 5, 5, 16, 11, 11);
        };
    }



    @Override
    protected void createBlockStateDefinition(
            StateDefinition.Builder<Block, BlockState> builder
    ) {
        builder.add(FACING);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        for (Direction direction : context.getNearestLookingDirections()) {
            BlockState state = defaultBlockState()
                    .setValue(FACING, direction);

            if (state.canSurvive(context.getLevel(), context.getClickedPos())) {
                return state;
            }
        }

        return null;
    }

    @Override
    public boolean canSurvive(
            BlockState state,
            LevelReader level,
            BlockPos pos
    ) {
        Direction direction = state.getValue(FACING);
        BlockPos supportPos = pos.relative(direction.getOpposite());

        return level.getBlockState(supportPos).isFaceSturdy(
                level,
                supportPos,
                direction
        );
    }
}
