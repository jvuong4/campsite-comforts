package io.github.jvuong4.campsitecomforts.items;

import io.github.jvuong4.campsitecomforts.registry.CCItems;
import net.minecraft.client.particle.Particle;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;

public class BurningMarshmallowStickItem extends Item {
	private final int burnTicks = 100;

	public BurningMarshmallowStickItem(Properties properties) {
		super(properties);
	}

	//marshmallows can freaking burn you wtffff !!!!
	@Override
	public ItemStack finishUsingItem(final ItemStack itemStack, final Level level, final LivingEntity entity) {
		if(level instanceof ServerLevel serverLevel) {
			spawnFlame(serverLevel, entity);
			if(!entity.fireImmune())
				entity.igniteForTicks(burnTicks);
		}
		return super.finishUsingItem(itemStack, level, entity);
	}

	//marshmallows can be weapons :)
	@Override
	public void hurtEnemy(final ItemStack itemStack, final LivingEntity mob, final LivingEntity attacker) {
		if(!mob.fireImmune()) {
			if (attacker instanceof Player playerOwner && mob instanceof Player playerTarget) {
				if (playerOwner.canHarmPlayer(playerTarget)) {
					mob.igniteForTicks(burnTicks);
				}
			}
			else {
				mob.igniteForTicks(burnTicks);
			}
		}

		Level level = attacker.level();
		if (level instanceof ServerLevel serverLevel) {
			spawnFlame(serverLevel, mob);
			spawnItemParticles(itemStack, serverLevel, attacker);
		}

		if(attacker instanceof Player person) {
			person.awardStat(Stats.ITEM_USED.get(this));
			InteractionHand hand = person.getUsedItemHand();
			if(!person.gameMode().isCreative()) {
				itemStack.shrink(1);
				level.playSound(
					null,
					attacker.getX(),
					attacker.getY(),
					attacker.getZ(),
					SoundEvents.ITEM_BREAK,
					SoundSource.NEUTRAL,
					0.5F,
					0.4F / (level.getRandom().nextFloat() * 0.4F + 0.8F)
				);
			}
		}

		super.hurtEnemy(itemStack, mob, attacker);
	}

	//spawn flame particles to show that you made them burn!
	private void spawnFlame(ServerLevel serverLevel, Entity entity) {
		serverLevel.sendParticles(ParticleTypes.FLAME,
			entity.getX(),
			entity.getY(0.5),
			entity.getZ(),
			8+ (int) (entity.getBbWidth() * entity.getBbHeight() / (entity.getBbWidth() + entity.getBbHeight())),
			entity.getBbWidth() * 0.6, entity.getBbHeight() * 0.6, entity.getBbWidth() * 0.6, 0.0);
	}

	//shatter the marshmallow on a stick...
	private void spawnItemParticles(ItemStack itemStack, ServerLevel serverLevel, Entity entity)
	{
		ItemParticleOption itemParticle = new ItemParticleOption(ParticleTypes.ITEM, CCItems.BURNING_MARSHMALLOW_ON_A_STICK);
		Vec3 viewVector = entity.getViewVector(1.0F);

		serverLevel.sendParticles(itemParticle,
			entity.getX() + viewVector.x * 0.5,
			entity.getEyeY() + viewVector.y * 0.5,
			entity.getZ() + viewVector.z * 0.5,
			10, 0.3, 0.2, 0.3, 0.0);
	}
}
