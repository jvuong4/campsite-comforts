package io.github.jvuong4.campsitecomforts.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.MushroomBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;

public class ButtonMushroom extends MushroomBlock {

	public ButtonMushroom(final ResourceKey<Feature> feature, final BlockBehaviour.Properties properties) {
		super(feature, properties);
	}

	@Override
	protected void randomTick(final BlockState state, final ServerLevel level, BlockPos pos, final RandomSource random) {
		if (random.nextInt(25) == 0) {
			if (!canSpread(level, pos)) {
				return;
			}

			BlockPos offset = pos.offset(random.nextInt(3) - 1, random.nextInt(2) - random.nextInt(2), random.nextInt(3) - 1);

			for (int i = 0; i < 4; i++) {
				if (canSpreadTo(level, offset)) {
					pos = offset;
				}

				offset = pos.offset(random.nextInt(3) - 1, random.nextInt(2) - random.nextInt(2), random.nextInt(3) - 1);
			}

			if (canSpreadTo(level, offset)) {
				level.setBlock(offset, state, 2);
			}
		}
	}
	public static boolean canSpreadTo(final LevelReader level, final BlockPos pos) {
		if (!level.isEmptyBlock(pos)) {
			return false;
		} else {
			BlockPos belowPos = pos.below();
			BlockState below = level.getBlockState(belowPos);
			if (below.is(BlockTags.OVERRIDES_MUSHROOM_LIGHT_REQUIREMENT)) {
				return true;
			} else {
				return canSupportCenter(level, pos);
			}
		}
	}
}
