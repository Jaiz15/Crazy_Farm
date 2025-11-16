package jaiz.crazyfarming.block.custom;

import jaiz.crazyfarming.block.BlockProperties;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public class SprinklerBlock extends Block {

    private static final VoxelShape SHAPE = Block.createColumnShape(12.0, 0.0, 8.0);
    public static final IntProperty SPRINKLER = BlockProperties.SPRINKLER;

    public SprinklerBlock(Settings settings) {
        super(settings);
        this.setDefaultState(this.stateManager.getDefaultState().with(SPRINKLER, 1));
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (state.get(SPRINKLER) < 5) {
            world.setBlockState(pos, state.with(SPRINKLER, state.get(SPRINKLER) + 1), Block.NOTIFY_LISTENERS);
        } else {
            world.setBlockState(pos, state.with(SPRINKLER, 1), Block.NOTIFY_LISTENERS);
        }
        return ActionResult.SUCCESS;
    }


    @Override
    protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return SHAPE;
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(SPRINKLER);
    }

}
