package io.github.jvuong4.campsitecomforts.datagen;

import io.github.jvuong4.campsitecomforts.registry.CCBlocks;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.data.PackOutput;

public class CCModels extends FabricModelProvider {
	public CCModels(FabricPackOutput output) {
		super(output);
	}


	@Override
	public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
		// ...public abstract void generateBlockStateModels(BlockModelGenerators blockModelGenerators);

		blockModelGenerators.createDoublePlant(CCBlocks.CATTAILS, BlockModelGenerators.PlantType.TINTED);
	}


	@Override
	public void generateItemModels(ItemModelGenerators itemModelGenerator) {
		// ...
	}
}
