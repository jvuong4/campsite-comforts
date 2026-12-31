package io.github.jvuong4.campsitecomforts.datagen;

import io.github.jvuong4.campsitecomforts.registry.CCBlocks;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;

public class CCModels extends FabricModelProvider {
	public CCModels(FabricPackOutput output) {
		super(output);
	}


	@Override
	public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
		blockModelGenerators.createPlantWithDefaultItem(CCBlocks.FOXGLOVE, CCBlocks.POTTED_FOXGLOVE, BlockModelGenerators.PlantType.TINTED);
		blockModelGenerators.createPlantWithDefaultItem(CCBlocks.WOLFSBANE, CCBlocks.POTTED_WOLFSBANE, BlockModelGenerators.PlantType.TINTED);
		blockModelGenerators.createPlantWithDefaultItem(CCBlocks.MARSH_MALLOW, CCBlocks.POTTED_MARSH_MALLOW, BlockModelGenerators.PlantType.TINTED);

		blockModelGenerators.createPlantWithDefaultItem(CCBlocks.BUTTON_MUSHROOM, CCBlocks.POTTED_BUTTON_MUSHROOM, BlockModelGenerators.PlantType.TINTED);

		//cattail is freaky
		//blockModelGenerators.createDoublePlant(CCBlocks.CATTAILS, BlockModelGenerators.PlantType.TINTED);
	}

	@Override
	public void generateItemModels(ItemModelGenerators itemModelGenerator) {


		//cattail is freaky
		//final Identifier CattailModel = ModelTemplates.FLAT_ITEM.
		//itemModelGenerator.createFlatItemModel(CCBlocks.CATTAILS.asItem(), ModelTemplates.FLAT_ITEM);
	}
}
