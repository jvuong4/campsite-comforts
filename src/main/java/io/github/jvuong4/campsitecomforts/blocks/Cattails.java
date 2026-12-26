package io.github.jvuong4.campsitecomforts.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;

public class Cattails extends DoublePlantBlock implements SimpleWaterloggedBlock, BonemealableBlock {
	private static final BooleanProperty WATERLOGGED;
	private static final VoxelShape SHAPE;

	public Cattails(final BlockBehaviour.Properties properties) {
		super(properties);
		this.registerDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateDefinition.any()).setValue(HALF, DoubleBlockHalf.LOWER)).setValue(WATERLOGGED, false)));
	}

	public @Nullable BlockState getStateForPlacement(final BlockPlaceContext context) {
		BlockState state = super.getStateForPlacement(context);
		return state != null ? copyWaterloggedFrom(context.getLevel(), context.getClickedPos(), state) : null;
	}

	public void setPlacedBy(final Level level, final BlockPos pos, final BlockState state, final @Nullable LivingEntity by, final ItemStack itemStack) {
		if (!level.isClientSide()) {
			BlockPos abovePos = pos.above();
			BlockState blockState = DoublePlantBlock.copyWaterloggedFrom(level, abovePos, (BlockState)((BlockState)this.defaultBlockState().setValue(HALF, DoubleBlockHalf.UPPER)));
			level.setBlockAndUpdate(abovePos, blockState);
		}

	}

	protected FluidState getFluidState(final BlockState state) {
		return (Boolean)state.getValue(WATERLOGGED) ? Fluids.WATER.getSource() : super.getFluidState(state);
	}

	protected boolean canSurvive(final BlockState state, final LevelReader level, final BlockPos pos) {
		if (state.getValue(HALF) == DoubleBlockHalf.UPPER) {
			return super.canSurvive(state, level, pos);
		} else {
			BlockPos belowPos = pos.below();
			BlockState belowState = level.getBlockState(belowPos);
			return this.mayPlaceOn(belowState, level, belowPos);
		}
	}

	protected BlockState updateShape(final BlockState state, final LevelReader level, final ScheduledTickAccess ticks, final BlockPos pos, final Direction directionToNeighbour, final BlockPos neighbourPos, final BlockState neighbourState, final RandomSource random) {
		if ((Boolean)state.getValue(WATERLOGGED)) {
			ticks.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
		}

		return super.updateShape(state, level, ticks, pos, directionToNeighbour, neighbourPos, neighbourState, random);
	}

	protected void createBlockStateDefinition(final StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(new Property[]{HALF, WATERLOGGED});
	}

	private boolean hasOtherHalf(final LevelReader level, final BlockPos pos, final BlockState state) {
		DoubleBlockHalf half = (DoubleBlockHalf)state.getValue(HALF);
		BlockState otherState = level.getBlockState(pos.relative(half.getDirectionToOther()));
		return otherState.is(this) && otherState.getValue(HALF) == half.getOtherHalf();
	}

	@Override
	protected boolean mayPlaceOn(final BlockState state, final BlockGetter level, final BlockPos pos) {
		return state.is(BlockTags.SUPPORTS_VEGETATION) || state.is(BlockTags.SUPPORTS_SMALL_DRIPLEAF) || level.getFluidState(pos.above()).isSourceOfType(Fluids.WATER) && super.mayPlaceOn(state, level, pos);
	}

	@Override
	public boolean isValidBonemealTarget(final LevelReader level, final BlockPos pos, final BlockState state, final BonemealSource source) {
		return this.hasOtherHalf(level, pos, state);
	}

	@Override
	public boolean isBonemealSuccess(final Level level, final RandomSource random, final BlockPos pos, final BlockState state, final BonemealSource source) {
		return true;
	}

	@Override
	public void performBonemeal(final ServerLevel level, final RandomSource random, final BlockPos pos, final BlockState state, final BonemealSource source) {
		popResource(level, pos, new ItemStack(this));
	}

	@Override
	protected float getMaxVerticalOffset() {
		return 0.1F;
	}

	static {
		WATERLOGGED = BlockStateProperties.WATERLOGGED;
		SHAPE = Block.column((double)12.0F, (double)0.0F, (double)13.0F);
	}
}
