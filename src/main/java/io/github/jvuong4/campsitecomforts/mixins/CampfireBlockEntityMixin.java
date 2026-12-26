package io.github.jvuong4.campsitecomforts.mixins;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Clearable;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.decoration.Cushion;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.crafting.CampfireCookingRecipe;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.CampfireBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;
import java.util.Objects;

import static net.minecraft.world.level.block.CampfireBlock.LIT;

@Mixin(CampfireBlockEntity.class)
public abstract class CampfireBlockEntityMixin extends BlockEntity implements Clearable {
	public CampfireBlockEntityMixin(BlockEntityType<?> type, BlockPos worldPosition, BlockState blockState) {
		super(type, worldPosition, blockState);
	}

	private static Holder<MobEffect> COZY_EFFECT = MobEffects.REGENERATION;

	@Inject(method = "cookTick", at = @At(value = "HEAD"))
	private static void cookTick(final ServerLevel level, final BlockPos pos, final BlockState state, final CampfireBlockEntity entity, final RecipeManager.CachedCheck<SingleRecipeInput, CampfireCookingRecipe> recipeCache, final CallbackInfo ci) {
		applyEffects(level, pos);
	}

	private static void applyEffects(final Level level, final BlockPos worldPosition) {
		if (!level.isClientSide()) {
			double range = (double)(3.25);

			int baseAmp = 0;
			int durationTicks = 80;
			int interval = 50;

			AABB bb = (new AABB(worldPosition)).inflate(range, -0.25, range);
			List<Player> players = level.getEntitiesOfClass(Player.class, bb);

			for(Player player : players) {
				if(player.distanceToSqr(bb.getCenter()) < range*range && player.isPassenger() && player.getVehicle() instanceof Cushion) {
					if(player.getEffect(COZY_EFFECT) == null || player.getEffect(COZY_EFFECT).getAmplifier() != baseAmp) {
						player.addEffect(new MobEffectInstance(COZY_EFFECT, durationTicks, baseAmp, true, true));
					}
					else if(player.getEffect(COZY_EFFECT).getDuration() + interval < durationTicks) {
						player.addEffect(new MobEffectInstance(COZY_EFFECT, player.getEffect(COZY_EFFECT).getDuration() + interval, baseAmp, true, true));
					}
				}
			}

		}
	}
}
