package jaiz.crazyfarming.block.custom;

import com.mojang.serialization.MapCodec;
import jaiz.crazyfarming.block.BlockProperties;
import jaiz.crazyfarming.block.ModBlocks;
import jaiz.crazyfarming.item.ModItems;
import net.minecraft.block.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;

public class CarrotCropBlock extends PlantBlock implements Fertilizable {
    public static final MapCodec<CarrotCropBlock> CODEC = createCodec(CarrotCropBlock::new);
    public static final IntProperty STAGE = BlockProperties.CROP_STAGES;

    private static final VoxelShape SHAPE_SEEDLING = Block.createColumnShape(16.0, 0.0, 4.0);
    private static final VoxelShape SHAPE_GROWING = Block.createColumnShape(16.0, 0.0, 10.0);
    private static final VoxelShape SHAPE_GROWN = Block.createColumnShape(16.0, 0.0, 13.0);
    private static final VoxelShape SHAPE_HUGE = Block.createColumnShape(16.0, 0.0, 16.0);
    private static final VoxelShape SHAPE_ROTTEN = Block.createColumnShape(16.0, 0.0, 9.0);

    public CarrotCropBlock(Settings settings) {
        super(settings);
        this.setDefaultState(this.stateManager.getDefaultState().with(STAGE, 0));
    }

    private static boolean hasFarmSoil(BlockView world, BlockPos pos) {
        return world.getBlockState(pos.down()).isOf(ModBlocks.FARMSOIL);
    }

    @Override
    protected boolean hasRandomTicks(BlockState state) {
        return state.get(STAGE) < 5;
    }

    @Override
    protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        int i = state.get(STAGE);

        BlockPos blockPosFarm = pos.down();
        BlockState blockStateFarm = world.getBlockState(blockPosFarm);

        if(hasFarmSoil(world, pos)){
            if(blockStateFarm.get(FarmSoilBlock.COMPOSTED) && blockStateFarm.get(FarmSoilBlock.HYDRATION) == 3 && hasFarmSoil(world, pos)){
                if (i < 3) {
                    if (random.nextInt(20) == 0) {
                        world.setBlockState(pos, state.with(STAGE, i + 1), Block.NOTIFY_LISTENERS);
                    }
                }
                if(i == 3){
                    if (random.nextInt(40) == 0) {
                        world.setBlockState(pos, state.with(STAGE, 4), Block.NOTIFY_LISTENERS);
                    }
                }
            } else if (blockStateFarm.get(FarmSoilBlock.COMPOSTED)) {
                if (i < 3) {
                    if (random.nextInt(30) == 0) {
                        world.setBlockState(pos, state.with(STAGE, i + 1), Block.NOTIFY_LISTENERS);
                    }
                }
            }
            if(blockStateFarm.get(FarmSoilBlock.HYDRATION) == 3 && hasFarmSoil(world, pos)){
                if (world.getBaseLightLevel(pos, 0) >= 9) {
                    if (i < 3) {
                        if (random.nextInt(20) == 0) {
                            world.setBlockState(pos, state.with(STAGE, i + 1), Block.NOTIFY_LISTENERS);
                        }
                    }
                }
                if (world.getBaseLightLevel(pos, 0) >= 9 && (random.nextInt(15)) == 0 && !blockStateFarm.get(FarmSoilBlock.COMPOSTED)) {
                    if(i >= 3){
                        if (random.nextInt(55) == 0) {
                            world.setBlockState(pos, state.with(STAGE, 5), Block.NOTIFY_LISTENERS);
                        }
                    }
                }
                if (world.getBaseLightLevel(pos, 0) >= 9 && (random.nextInt(7)) == 0)  {
                    if(i == 3){
                        if (random.nextInt(55) == 0) {
                            world.setBlockState(pos, state.with(STAGE, 4), Block.NOTIFY_LISTENERS);
                        }
                    }
                }
            } else if (world.getBaseLightLevel(pos, 0) >= 9) {
                if (i < 3) {
                    if (random.nextInt(25) == 0) {
                        world.setBlockState(pos, state.with(STAGE, i + 1), Block.NOTIFY_LISTENERS);
                    }
                }
                if (world.getBaseLightLevel(pos, 0) >= 9 && (random.nextInt(5)) == 0 && !blockStateFarm.get(FarmSoilBlock.COMPOSTED)) {
                    if(i >= 3){
                        if (random.nextInt(40) == 0) {
                            world.setBlockState(pos, state.with(STAGE, 5), Block.NOTIFY_LISTENERS);
                        }
                    }
                }
                if (world.getBaseLightLevel(pos, 0) >= 9 && (random.nextInt(10)) == 0 && !blockStateFarm.get(FarmSoilBlock.COMPOSTED)) {
                    if(i == 3){
                        if (random.nextInt(65) == 0) {
                            world.setBlockState(pos, state.with(STAGE, 4), Block.NOTIFY_LISTENERS);
                        }
                    }
                }
            }
        }
    }

    @Override
    protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
        return floor.isOf(ModBlocks.FARMSOIL);
    }


    @Override
    protected MapCodec<? extends CarrotCropBlock> getCodec() {
        return CODEC;
    }

    @Override
    protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) {
        return new ItemStack(ModItems.REGULAR_CARROT);
    }

    @Override
    public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
        return state.get(STAGE) < 3;
    }

    @Override
    public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
        return true;
    }

    public void applyGrowth(World world, BlockPos pos, BlockState state) {
        int i = Math.min(3, state.get(STAGE) + world.random.nextInt(2) + 1);
        world.setBlockState(pos, state.with(STAGE, i), Block.NOTIFY_LISTENERS);
    }

    @Override
    public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
        this.applyGrowth(world, pos, state);
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(STAGE);
    }

    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        if(state.get(STAGE) < 2){
            return SHAPE_SEEDLING;
        } else if (state.get(STAGE) == 2)
        {
            return SHAPE_GROWING;
        }
        else if (state.get(STAGE) == 3)
        {
            return SHAPE_GROWN;
        }
        else if (state.get(STAGE) == 4)
        {
            return SHAPE_HUGE;
        }
        return SHAPE_ROTTEN;
    }

    private static boolean isWateringItem(ItemStack stack) {
        return stack.isOf(ModItems.WATERING_CAN);
    }

    @Override
    protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity user, Hand hand, BlockHitResult hit) {
        BlockPos blockPosFarm = pos.down();
        BlockState blockStateFarm = world.getBlockState(blockPosFarm);

        if(hasFarmSoil(world, pos)){
        if (isWateringItem(stack) && blockStateFarm.get(FarmSoilBlock.HYDRATION) < 4) {
            world.playSound(user, pos, SoundEvents.ENTITY_BOAT_PADDLE_WATER, SoundCategory.BLOCKS, 1, 1);
            for (int i = 0; i < world.getRandom().nextInt(8) + 5; i++) {
                world.addParticleClient(ParticleTypes.FALLING_WATER,
                        pos.getX() + (world.random.nextBetween(0, 10) * 0.1),
                        pos.getY() + 0.25f,
                        pos.getZ() + (world.random.nextBetween(0, 10) * 0.1),

                        (1) * 0.25f, -0.0025, (1) * 0.25f);
            }
            world.setBlockState(blockPosFarm, blockStateFarm.with(FarmSoilBlock.HYDRATION, 3));
            return ActionResult.SUCCESS;
        }}
        else {
            return ActionResult.PASS;
        }
        return ActionResult.PASS;
    }
}
