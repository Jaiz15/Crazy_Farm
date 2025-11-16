package jaiz.crazyfarming.block.custom;

import com.mojang.serialization.MapCodec;
import jaiz.crazyfarming.block.BlockProperties;
import jaiz.crazyfarming.block.ModBlocks;
import net.minecraft.block.*;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCollisionHandler;
import net.minecraft.entity.mob.RavagerEntity;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.GameRules;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;


public class ComplicatedCropBlock extends PlantBlock implements Fertilizable {
    public static final MapCodec<net.minecraft.block.CropBlock> CODEC = createCodec(net.minecraft.block.CropBlock::new);
    public static final int MAX_STAGE = 10;
    public static final IntProperty STAGE = BlockProperties.CROP_STAGES;
    private static final VoxelShape[] SHAPES_BY_STAGE = Block.createShapeArray(10, age -> Block.createColumnShape(16.0, 0.0, 2 + age * 2));

    @Override
    public MapCodec<? extends net.minecraft.block.CropBlock> getCodec() {
        return CODEC;
    }

    public ComplicatedCropBlock(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState(this.stateManager.getDefaultState().with(this.getStageProperty(), 0));
    }

    @Override
    protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return SHAPES_BY_STAGE[this.getStage(state)];
    }

    @Override
    protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
        return floor.isOf(Blocks.FARMLAND) || floor.isOf(ModBlocks.FARMSOIL);
    }

    protected IntProperty getStageProperty() {
        return STAGE;
    }

    public int getMaxStage() {
        return 10;
    }

    public int getStage(BlockState state) {
        return state.get(this.getStageProperty());
    }

    public BlockState withStage(int stage) {
        return this.getDefaultState().with(this.getStageProperty(), stage);
    }

    public final boolean isMature(BlockState state) {
        return this.getStage(state) >= this.getMaxStage();
    }

    @Override
    protected boolean hasRandomTicks(BlockState state) {
        return !this.isMature(state);
    }

    @Override
    protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        if (world.getBaseLightLevel(pos, 0) >= 9) {
            int i = this.getStage(state);
            if (i < this.getMaxStage()) {

                if (random.nextInt((int)(25.0F) + 1) == 0) {
                    world.setBlockState(pos, this.withStage(i + 1), Block.NOTIFY_LISTENERS);
                }
            }
        }
    }

    public void applyGrowth(World world, BlockPos pos, BlockState state) {
        int i = Math.min(this.getMaxStage(), this.getStage(state) + 1);
        world.setBlockState(pos, this.withStage(i), Block.NOTIFY_LISTENERS);
    }

    @Override
    protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
        return hasEnoughLightAt(world, pos) && super.canPlaceAt(state, world, pos);
    }

    protected static boolean hasEnoughLightAt(WorldView world, BlockPos pos) {
        return world.getBaseLightLevel(pos, 0) >= 8;
    }

    @Override
    protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler, boolean bl) {
        if (world instanceof ServerWorld serverWorld && entity instanceof RavagerEntity && serverWorld.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING)) {
            serverWorld.breakBlock(pos, true, entity);
        }

        super.onEntityCollision(state, world, pos, entity, handler, bl);
    }

    protected ItemConvertible getSeedsItem() {
        return Items.WHEAT_SEEDS;
    }

    @Override
    protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) {
        return new ItemStack(this.getSeedsItem());
    }

    @Override
    public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
        return !this.isMature(state);
    }

    @Override
    public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
        return true;
    }

    @Override
    public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
        this.applyGrowth(world, pos, state);
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(STAGE);
    }
}
