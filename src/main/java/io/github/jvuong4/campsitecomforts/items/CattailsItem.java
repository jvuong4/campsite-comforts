package io.github.jvuong4.campsitecomforts.items;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.Vec3;

public class CattailsItem extends BlockItem {

	public CattailsItem(Block block, Properties properties) {
		super(block, properties);
	}

	@Override
	public ItemStack finishUsingItem(final ItemStack itemStack, final Level level, final LivingEntity entity) {
		//Consumable consumable = (Consumable)itemStack.get(DataComponents.CONSUMABLE);
		if(level instanceof ServerLevel serverLevel) {
			Vec3 viewVector = entity.getViewVector(1.0F);

			serverLevel.sendParticles(ParticleTypes.DUST_PLUME,
				entity.getX() + viewVector.x * 0.5,
				entity.getEyeY() + viewVector.y * 0.5,
				entity.getZ() + viewVector.z * 0.5,
				10, 0.3, 0.2, 0.3, 0.0);

			DamageSource damageSource = entity.damageSources().cactus();
			entity.hurtServer(serverLevel,damageSource,1f);

			ItemStack byproduct = new ItemStack(Items.STRING);
			ItemEntity byproductEntity = new ItemEntity(serverLevel, entity.getX(), entity.getY(), entity.getZ(), byproduct);
			serverLevel.addFreshEntity(byproductEntity);
		}

		return super.finishUsingItem(itemStack, level, entity);
	}

}
