package io.github.jvuong4.campsitecomforts;

import io.github.jvuong4.campsitecomforts.registry.*;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CampsiteComforts implements ModInitializer {
	public static final String ID = "campsite_comforts";
	public static final Logger LOGGER = LoggerFactory.getLogger(ID);

	@Override
	public void onInitialize() {
		LOGGER.info("[Campsite Comforts] roasting marshmallows by the fire...");

		CCDataComponents.init();
		CCBlocks.init();
		CCItems.init();
	}
}
