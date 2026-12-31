package io.github.jvuong4.campsitecomforts.registry;

import io.github.jvuong4.campsitecomforts.CampsiteComforts;
import io.github.jvuong4.campsitecomforts.items.BurningMarshmallowStickItem;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.ItemAttributeModifiers;

import java.util.function.Function;


public class CCItems {

	public static Item MARSHMALLOW = register("marshmallow", Item:: new,
		new Item.Properties().food(
			new FoodProperties.Builder()
				.nutrition(1)
				.saturationModifier(0.2f)
				.alwaysEdible().build(),
			Consumable.builder()
				.consumeSeconds(0.8F).build()
		));

	public static Item MARSHMALLOW_ON_A_STICK = register("marshmallow_stick", Item:: new,
		new Item.Properties().food(
			new FoodProperties.Builder()
				.nutrition(1)
				.saturationModifier(0.2f)
				.alwaysEdible().build(),
			Consumable.builder()
				.consumeSeconds(0.8F).build()
		).usingConvertsTo(Items.STICK));

	public static Item COOKED_MARSHMALLOW = register("cooked_marshmallow", Item:: new,
		new Item.Properties().food(
			new FoodProperties.Builder()
				.nutrition(4)
				.saturationModifier(1.3f)
				.alwaysEdible().build(),
			Consumable.builder()
				.consumeSeconds(0.8F).build()
		));

	public static Item COOKED_MARSHMALLOW_ON_A_STICK = register("cooked_marshmallow_stick", Item:: new,
		new Item.Properties().food(
			new FoodProperties.Builder()
				.nutrition(4)
				.saturationModifier(1.3f)
				.alwaysEdible().build(),
			Consumable.builder()
				.consumeSeconds(0.8F).build()
		).usingConvertsTo(Items.STICK));

	public static Item BURNT_MARSHMALLOW = register("burnt_marshmallow", Item:: new,
		new Item.Properties().food(
			new FoodProperties.Builder()
				.nutrition(2)
				.saturationModifier(0.4f)
				.alwaysEdible().build(),
			Consumable.builder()
				.consumeSeconds(0.8F).build()
		));

	public static Item BURNT_MARSHMALLOW_ON_A_STICK = register("burnt_marshmallow_stick", Item:: new,
		new Item.Properties().food(
			new FoodProperties.Builder()
				.nutrition(2)
				.saturationModifier(0.4f)
				.alwaysEdible().build(),
			Consumable.builder()
				.consumeSeconds(0.8F).build()
		).usingConvertsTo(Items.STICK));

	public static BurningMarshmallowStickItem BURNING_MARSHMALLOW_ON_A_STICK = register("burning_marshmallow_stick", BurningMarshmallowStickItem:: new,
		new BurningMarshmallowStickItem.Properties()
			.food(
				new FoodProperties.Builder()
					.nutrition(1)
					.saturationModifier(0.2f)
					.alwaysEdible().build(),
				Consumable.builder()
					.consumeSeconds(0.8F).build()
			)
			.attributes(
				ItemAttributeModifiers.builder()
					.add(
						Attributes.ATTACK_DAMAGE,
						new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID, 2.0F, AttributeModifier.Operation.ADD_VALUE),
						EquipmentSlotGroup.MAINHAND
					)
					.add(
						Attributes.ATTACK_SPEED,
						new AttributeModifier(Item.BASE_ATTACK_SPEED_ID, -2.4, AttributeModifier.Operation.ADD_VALUE),
						EquipmentSlotGroup.MAINHAND
					)
					.build()
			)
			.usingConvertsTo(Items.STICK)
			.stacksTo(64));



	public static <T extends Item> T register(String name, Function<Item.Properties, T> itemFactory, Item.Properties settings) {
		// Create the item key.
		ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(CampsiteComforts.ID, name));

		// Create the item instance.
		T item = itemFactory.apply(settings.setId(itemKey));

		// Register the item.
		Registry.register(BuiltInRegistries.ITEM, itemKey, item);

		return item;
	}

	public static final ResourceKey<CreativeModeTab> CUSTOM_CREATIVE_TAB_KEY = ResourceKey.create(
		BuiltInRegistries.CREATIVE_MODE_TAB.key(), Identifier.fromNamespaceAndPath(CampsiteComforts.ID, "creative_tab")
	);
	public static final CreativeModeTab CUSTOM_CREATIVE_TAB = FabricCreativeModeTab.builder()
		.icon(() -> new ItemStack(CCBlocks.CATTAILS))
		.title(Component.translatable("creativeTab.campsite_comforts"))
		.displayItems((params, output) -> {
			output.accept(MARSHMALLOW);
			output.accept(MARSHMALLOW_ON_A_STICK);
			output.accept(COOKED_MARSHMALLOW);
			output.accept(COOKED_MARSHMALLOW_ON_A_STICK);
			output.accept(BURNT_MARSHMALLOW);
			output.accept(BURNT_MARSHMALLOW_ON_A_STICK);
			output.accept(BURNING_MARSHMALLOW_ON_A_STICK);

			output.accept(CCBlocks.CATTAILS);
			output.accept(CCBlocks.FOXGLOVE);
			output.accept(CCBlocks.WOLFSBANE);
			output.accept(CCBlocks.MARSH_MALLOW);

			output.accept(CCBlocks.CHANTERELLE);
			output.accept(CCBlocks.MATSUTAKE);
			output.accept(CCBlocks.BUTTON_MUSHROOM);
		})
		.build();

	public static void init() {
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, CUSTOM_CREATIVE_TAB_KEY, CUSTOM_CREATIVE_TAB);
	}
}
