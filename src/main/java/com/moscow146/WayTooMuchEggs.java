package com.moscow146;

import com.moscow146.registries.ModEntities;
import com.moscow146.registries.ModItems;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WayTooMuchEggs implements ModInitializer {
	public static final String MOD_ID = "eggs";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
        ModEntities.initialize();
        ModItems.initialize();

		LOGGER.info("Way Too Much Eggs initialized!");
	}
}