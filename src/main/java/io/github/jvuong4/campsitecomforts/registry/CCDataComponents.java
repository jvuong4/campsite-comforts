package io.github.jvuong4.campsitecomforts.registry;

import com.mojang.serialization.Codec;
import io.github.jvuong4.campsitecomforts.CampsiteComforts;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

public class CCDataComponents {

	public static final DataComponentType<Integer> POISONED_WINE_TICKS = Registry.register(
		BuiltInRegistries.DATA_COMPONENT_TYPE,
		Identifier.fromNamespaceAndPath(CampsiteComforts.ID, "poisoned_wine_ticks"),
		DataComponentType.<Integer>builder().persistent(Codec.INT).build()
	);

	public static void init() {}
}
