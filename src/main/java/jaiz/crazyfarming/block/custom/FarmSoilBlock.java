package jaiz.crazyfarming.block.custom;

import com.mojang.serialization.MapCodec;
import jaiz.crazyfarming.block.BlockProperties;
import jaiz.crazyfarming.block.ModBlocks;
import jaiz.crazyfarming.item.ModItems;
import net.minecraft.block.*;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.IntProperty;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.GameRules;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.tick.ScheduledTickView;
import org.jetbrains.annotations.Nullable;

public class FarmSoilBlock extends Block {



    public static final MapCodec<FarmlandBlock> CODEC = createCodec(FarmlandBlock::new);
    public static final IntProperty HYDRATION = BlockProperties.HYDRATION;
    public static final BooleanProperty COMPOSTED = BlockProperties.COMPOSTED;
    private static final VoxelShape SHAPE = Block.createColumnShape(16.0, 0.0, 15.0);
    public static final int MAX_HYDRATION = 4;

    @Override
    public MapCodec<FarmlandBlock> getCodec() {
        return CODEC;
    }

    public FarmSoilBlock(Settings settings) {
        super(settings);
        this.setDefaultState(this.stateManager.getDefaultState().with(HYDRATION, 0).with(COMPOSTED, false));
    }

    @Override
    protected BlockState getStateForNeighborUpdate(
            BlockState state,
            WorldView world,
            ScheduledTickView tickView,
            BlockPos pos,
            Direction direction,
            BlockPos neighborPos,
            BlockState neighborState,
            Random random
    ) {
        if (direction == Direction.UP && !state.canPlaceAt(world, pos)) {
            tickView.scheduleBlockTick(pos, this, 1);
        }

        return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
    }

    @Override
    protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
        BlockState blockState = world.getBlockState(pos.up());
        return !blockState.isSolid() || blockState.getBlock() instanceof FenceGateBlock || blockState.getBlock() instanceof PistonExtensionBlock;
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        return !this.getDefaultState().canPlaceAt(ctx.getWorld(), ctx.getBlockPos()) ? Blocks.DIRT.getDefaultState() : super.getPlacementState(ctx);
    }

    @Override
    protected boolean hasSidedTransparency(BlockState state) {
        return true;
    }

    @Override
    protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return SHAPE;
    }

    @Override
    protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        if (!state.canPlaceAt(world, pos)) {
            setToDirt(null, state, world, pos);
        }
    }

    @Override
    protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        int i = state.get(HYDRATION);

        if(world.random.nextInt(25) == 0 && state.get(COMPOSTED) && !hasCrop(world, pos)){
            world.setBlockState(pos, state.with(COMPOSTED, false), Block.NOTIFY_LISTENERS);
        }

        if(isDrySprinklerNearby(world, pos) && !(state.get(HYDRATION) == 0)) {
            world.setBlockState(pos, state.with(HYDRATION,  0), Block.NOTIFY_LISTENERS);
        }
        else if(isDampSprinklerNearby(world, pos) && !(state.get(HYDRATION) == 1)) {
            world.setBlockState(pos, state.with(HYDRATION,  1), Block.NOTIFY_LISTENERS);
        }
        else if(isWetSprinklerNearby(world, pos) && !(state.get(HYDRATION) == 2)) {
            world.setBlockState(pos, state.with(HYDRATION,  2), Block.NOTIFY_LISTENERS);
        }
        else if(isHydratedSprinklerNearby(world, pos) && !(state.get(HYDRATION) == 3)) {
            world.setBlockState(pos, state.with(HYDRATION,  3), Block.NOTIFY_LISTENERS);
        }
        else if(isFloodedSprinklerNearby(world, pos) && !(state.get(HYDRATION) == 4)) {
            world.setBlockState(pos, state.with(HYDRATION,  4), Block.NOTIFY_LISTENERS);
        }

        if(!isASprinklerNearby(world, pos)){
            if (!isWaterNearby(world, pos) && !world.hasRain(pos.up())) {
                if (i > 0 && world.random.nextInt(2) == 0 && !isASprinklerNearby(world, pos)) {
                    world.setBlockState(pos, state.with(HYDRATION, i - 1), Block.NOTIFY_LISTENERS);
                } else if (!hasCrop(world, pos) && i == 0) {
                    setToDirt(null, state, world, pos);
                }
            } else if (i < 4) {
                world.setBlockState(pos, state.with(HYDRATION,  state.get(HYDRATION) + 1), Block.NOTIFY_LISTENERS);
            }
        }
    }

    private static boolean isWateringItem(ItemStack stack) {
        return stack.isOf(ModItems.WATERING_CAN);
    }
    private static boolean isCompostingItem(ItemStack stack) {
        return stack.isOf(Items.BONE_MEAL);
    }

    public static void hydrate(@Nullable Entity user, World world, BlockPos pos, BlockState state) {
        BlockState blockState = state.with(HYDRATION, state.get(HYDRATION) + 1);
        world.setBlockState(pos, blockState, Block.NOTIFY_ALL);
    }

    public static void compost(@Nullable Entity user, World world, BlockPos pos, BlockState state) {
        BlockState blockState = state.with(COMPOSTED, true);
        world.setBlockState(pos, blockState, Block.NOTIFY_ALL);
    }

    @Override
    protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity user, Hand hand, BlockHitResult hit) {
        if (isWateringItem(stack) && state.get(HYDRATION) < 4) {
            hydrate(user, world, pos, state);
            world.playSound(user, pos, SoundEvents.ENTITY_BOAT_PADDLE_WATER, SoundCategory.BLOCKS, 1, 1);
            for (int i = 0; i < world.getRandom().nextInt(8) + 5; i++) {
                world.addParticleClient(ParticleTypes.FALLING_WATER,
                        pos.getX() + (world.random.nextBetween(0, 10) * 0.1),
                        pos.getY() + 1,
                        pos.getZ() + (world.random.nextBetween(0, 10) * 0.1),

                        (1) * 0.25f, -0.0025, (1) * 0.25f);
            }
            return ActionResult.SUCCESS;
        } else if (isCompostingItem(stack) && !state.get(COMPOSTED))
        {
            compost(user, world, pos, state);
            world.playSound(user, pos, SoundEvents.ITEM_BONE_MEAL_USE, SoundCategory.BLOCKS, 1, 1);
            if (!user.getAbilities().creativeMode) {
                stack.decrement(1);
            }
            for (int i = 0; i < world.getRandom().nextInt(8) + 5; i++) {
                world.addParticleClient(ParticleTypes.HAPPY_VILLAGER,
                        pos.getX() + (world.random.nextBetween(0, 10) * 0.1),
                        pos.getY() + 1,
                        pos.getZ() + (world.random.nextBetween(0, 10) * 0.1),

                        (1) * 0.25f, -0.0025, (1) * 0.25f);
            }
            return ActionResult.SUCCESS;
        }
        else {
            return ActionResult.PASS;
        }
    }

    @Override
    public void onLandedUpon(World world, BlockState state, BlockPos pos, Entity entity, double fallDistance) {
        if (world instanceof ServerWorld serverWorld
                && world.random.nextFloat() < fallDistance - 0.5
                && entity instanceof LivingEntity
                && (entity instanceof PlayerEntity || serverWorld.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING))
                && entity.getWidth() * entity.getWidth() * entity.getHeight() > 0.512F) {
            setToDirt(entity, state, world, pos);
        }

        super.onLandedUpon(world, state, pos, entity, fallDistance);
    }

    public static void setToDirt(@Nullable Entity entity, BlockState state, World world, BlockPos pos) {
        BlockState blockState = pushEntitiesUpBeforeBlockChange(state, Blocks.DIRT.getDefaultState(), world, pos);
        world.setBlockState(pos, blockState);
        world.emitGameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Emitter.of(entity, blockState));
    }

    private static boolean hasCrop(BlockView world, BlockPos pos) {
        return world.getBlockState(pos.up()).isIn(BlockTags.MAINTAINS_FARMLAND);
    }

    private static boolean isWaterNearby(WorldView world, BlockPos pos) {
        for (BlockPos blockPos : BlockPos.iterate(pos.add(-4, 0, -4), pos.add(4, 1, 4))) {
            if (world.getFluidState(blockPos).isIn(FluidTags.WATER)) {
                return true;
            }
        }

        return false;
    }

    private static boolean isDrySprinklerNearby(WorldView world, BlockPos pos) {
        for (BlockPos blockPosSprinkler : BlockPos.iterate(pos.add(-4, -1, -4), pos.add(4, 2, 4))) {
            BlockState blockStateSprinkler = world.getBlockState(blockPosSprinkler);
            if(blockStateSprinkler.isOf(ModBlocks.SPRINKLER)){
                if (blockStateSprinkler.get(SprinklerBlock.SPRINKLER) == 1) {
                    return true;
                }
            }
        }

        return false;
    }

    private static boolean isDampSprinklerNearby(WorldView world, BlockPos pos) {
        for (BlockPos blockPosSprinkler : BlockPos.iterate(pos.add(-4, -1, -4), pos.add(4, 2, 4))) {
            BlockState blockStateSprinkler = world.getBlockState(blockPosSprinkler);
            if(blockStateSprinkler.isOf(ModBlocks.SPRINKLER)){
                if (blockStateSprinkler.get(SprinklerBlock.SPRINKLER) == 2) {
                    return true;
                }
            }
        }

        return false;
    }

    private static boolean isWetSprinklerNearby(WorldView world, BlockPos pos) {
        for (BlockPos blockPosSprinkler : BlockPos.iterate(pos.add(-4, -1, -4), pos.add(4, 2, 4))) {
            BlockState blockStateSprinkler = world.getBlockState(blockPosSprinkler);
            if(blockStateSprinkler.isOf(ModBlocks.SPRINKLER)){
                if (blockStateSprinkler.get(SprinklerBlock.SPRINKLER) == 3) {
                    return true;
                }
            }
        }

        return false;
    }

    private static boolean isHydratedSprinklerNearby(WorldView world, BlockPos pos) {
        for (BlockPos blockPosSprinkler : BlockPos.iterate(pos.add(-4, -1, -4), pos.add(4, 2, 4))) {
            BlockState blockStateSprinkler = world.getBlockState(blockPosSprinkler);
            if(blockStateSprinkler.isOf(ModBlocks.SPRINKLER)){
                if (blockStateSprinkler.get(SprinklerBlock.SPRINKLER) == 4) {
                    return true;
                }
            }
        }

        return false;
    }

    private static boolean isFloodedSprinklerNearby(WorldView world, BlockPos pos) {
        for (BlockPos blockPosSprinkler : BlockPos.iterate(pos.add(-4, -1, -4), pos.add(4, 2, 4))) {
            BlockState blockStateSprinkler = world.getBlockState(blockPosSprinkler);
            if(blockStateSprinkler.isOf(ModBlocks.SPRINKLER)){
                if (blockStateSprinkler.get(SprinklerBlock.SPRINKLER) == 5) {
                    return true;
                }
            }
        }

        return false;
    }

    private static boolean isASprinklerNearby(WorldView world, BlockPos pos) {
        for (BlockPos blockPosSprinkler : BlockPos.iterate(pos.add(-4, -1, -4), pos.add(4, 2, 4))) {
            BlockState blockStateSprinkler = world.getBlockState(blockPosSprinkler);
            if(blockStateSprinkler.isOf(ModBlocks.SPRINKLER)){
                    return true;
            }
        }

        return false;
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(HYDRATION, COMPOSTED);
    }

    @Override
    protected boolean canPathfindThrough(BlockState state, NavigationType type) {
        return false;
    }

}
