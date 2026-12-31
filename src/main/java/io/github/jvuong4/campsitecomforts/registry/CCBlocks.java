package io.github.jvuong4.campsitecomforts.registry;

import io.github.jvuong4.campsitecomforts.CampsiteComforts;
import io.github.jvuong4.campsitecomforts.blocks.*;
import io.github.jvuong4.campsitecomforts.items.CattailsItem;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.fabricmc.fabric.impl.datagen.client.SoundTypeBuilderImpl;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.features.TreeFeatures;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;


import java.util.function.Function;

public class CCBlocks {

	public static FlowerBlock FOXGLOVE = registerPlant("foxglove", p -> new FlowerBlock(MobEffects.SLOWNESS, 11.0F, p),
		BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollision().instabreak().sound(BlockSoundSets.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.POPPED), true, ContextIntProviders.COMPOSTABLE_MEDIUM);
	public static FlowerBlock WOLFSBANE = registerPlant("wolfsbane", p -> new FlowerBlock(MobEffects.POISON, 11.0F, p),
		BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollision().instabreak().sound(BlockSoundSets.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.POPPED), true, ContextIntProviders.COMPOSTABLE_MEDIUM);
	public static FlowerBlock MARSH_MALLOW = registerPlant("marsh_mallow", p -> new FlowerBlock(MobEffects.SATURATION, 0.35F, p),
		BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollision().instabreak().sound(BlockSoundSets.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.POPPED), true, ContextIntProviders.COMPOSTABLE_MEDIUM);

	//mushrooms will bonemeal into brown mushrooms for now because i am fake and gay and refuse to make treefeatures (so true -gabe)
	//unless someone would like to texture some mushrooms blocks? and build some giant mushrooms
	public static MushroomBlock MATSUTAKE = registerPlant("matsutake",p -> new MushroomBlock(TreeFeatures.HUGE_BROWN_MUSHROOM, p),
		BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BROWN).noCollision().randomTicks().instabreak().sound(BlockSoundSets.GRASS).postProcess((state, level, pos) -> pos).pushReaction(PushReaction.POPPED), true, ContextIntProviders.COMPOSTABLE_MEDIUM);
	public static MushroomBlock CHANTERELLE = registerPlant("chanterelle",p -> new MushroomBlock(TreeFeatures.HUGE_BROWN_MUSHROOM, p),
		BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_YELLOW).noCollision().randomTicks().instabreak().sound(BlockSoundSets.GRASS).postProcess((state, level, pos) -> pos).pushReaction(PushReaction.POPPED), true, ContextIntProviders.COMPOSTABLE_MEDIUM);
	//TODO: give button mushrooms unique behavior slighly different from other mushrooms
		//they need to be able to spread regardless of light level
	public static ButtonMushroom BUTTON_MUSHROOM = registerPlant("button_mushroom",p -> new ButtonMushroom(TreeFeatures.HUGE_BROWN_MUSHROOM, p),
		BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_WHITE).noCollision().randomTicks().instabreak().sound(BlockSoundSets.GRASS).postProcess((state, level, pos) -> pos).pushReaction(PushReaction.POPPED), true, ContextIntProviders.COMPOSTABLE_LOW_MEDIUM);

	public static FlowerPotBlock POTTED_FOXGLOVE = registerPot("potted_foxglove", p -> new FlowerPotBlock(FOXGLOVE, p), Blocks.flowerPotProperties());
	public static FlowerPotBlock POTTED_WOLFSBANE = registerPot("potted_wolfsbane", p -> new FlowerPotBlock(WOLFSBANE, p), Blocks.flowerPotProperties());
	public static FlowerPotBlock POTTED_MARSH_MALLOW = registerPot("potted_marsh_mallow", p -> new FlowerPotBlock(MARSH_MALLOW, p), Blocks.flowerPotProperties());

	public static FlowerPotBlock POTTED_MATSUTAKE = registerPot("potted_matsutake", p -> new FlowerPotBlock(MATSUTAKE, p), Blocks.flowerPotProperties());
	public static FlowerPotBlock POTTED_BUTTON_MUSHROOM = registerPot("potted_button_mushroom", p -> new FlowerPotBlock(BUTTON_MUSHROOM, p), Blocks.flowerPotProperties());
	public static Cattails CATTAILS = registerCattail("cattails", p -> new Cattails(p),
		BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollision().instabreak().sound(BlockSoundSets.GRASS).offsetType(BlockBehaviour.OffsetType.XYZ).pushReaction(PushReaction.POPPED), true, ContextIntProviders.COMPOSTABLE_MEDIUM);

	private static <T extends Block> T register(String name, Function<BlockBehaviour.Properties, T> blockFactory, BlockBehaviour.Properties settings, boolean shouldRegisterItem) {
		// Create a registry key for the block
		ResourceKey<Block> blockKey = keyOfBlock(name);
		// Create the block instance
		T block = blockFactory.apply(settings.setId(blockKey));

		// Sometimes, you may not want to register an item for the block.
		// Eg: if it's a technical block like `minecraft:moving_piston` or `minecraft:end_gateway`
		if (shouldRegisterItem) {
			// Items need to be registered with a different type of registry key, but the ID
			// can be the same.
			ResourceKey<Item> itemKey = keyOfItem(name);

			BlockItem blockItem = new BlockItem(block, new Item.Properties().setId(itemKey).useBlockDescriptionPrefix());
			Registry.register(BuiltInRegistries.ITEM, itemKey, blockItem);
		}
		return Registry.register(BuiltInRegistries.BLOCK, blockKey, block);
	}

	private static <T extends Block> T registerPlant(String name, Function<BlockBehaviour.Properties, T> blockFactory, BlockBehaviour.Properties settings, boolean shouldRegisterItem, ResourceKey<ContextIntProvider> compostLevel) {
		// Create a registry key for the block
		ResourceKey<Block> blockKey = keyOfBlock(name);
		// Create the block instance
		T block = blockFactory.apply(settings.setId(blockKey));

		//literally the only difference from register() is that this lets us use these plants for compost
		if (shouldRegisterItem) {
			ResourceKey<Item> itemKey = keyOfItem(name);
			BlockItem blockItem = new BlockItem(block, new Item.Properties().setId(itemKey).useBlockDescriptionPrefix().compostable(compostLevel));
			Registry.register(BuiltInRegistries.ITEM, itemKey, blockItem);
		}
		return Registry.register(BuiltInRegistries.BLOCK, blockKey, block);
	}

	private static FlowerPotBlock registerPot(String name, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties settings) {
		ResourceKey<Block> blockKey = keyOfBlock(name);
		FlowerPotBlock block = (FlowerPotBlock)blockFactory.apply(settings.setId(blockKey));
		return Registry.register(BuiltInRegistries.BLOCK, blockKey, block);
	}

	private static <T extends Block> T registerCattail(String name, Function<BlockBehaviour.Properties, T> blockFactory, BlockBehaviour.Properties settings, boolean shouldRegisterItem, ResourceKey<ContextIntProvider> compostLevel) {
		ResourceKey<Block> blockKey = keyOfBlock(name);
		T block = blockFactory.apply(settings.setId(blockKey));
		if (shouldRegisterItem) {
			ResourceKey<Item> itemKey = keyOfItem(name);
			CattailsItem blockItem = new CattailsItem(block, new CattailsItem.Properties()
				.setId(itemKey)
				.useBlockDescriptionPrefix()
				.compostable(compostLevel)
				.food(new FoodProperties.Builder()
						.nutrition(1).saturationModifier(0.2f).alwaysEdible().build(),
					Consumable.builder()
						.consumeSeconds(0.8F).build()));
			Registry.register(BuiltInRegistries.ITEM, itemKey, blockItem);
		}
		return Registry.register(BuiltInRegistries.BLOCK, blockKey, block);
	}

	private static ResourceKey<Block> keyOfBlock(String name) {
		return ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(CampsiteComforts.ID, name));
	}
	private static ResourceKey<Item> keyOfItem(String name) {
		return ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(CampsiteComforts.ID, name));
	}



	public static void init() {

	}
}
