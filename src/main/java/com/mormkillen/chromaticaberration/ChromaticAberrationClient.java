package com.mormkillen.chromaticaberration;

import com.mormkillen.chromaticaberration.client.AberrationRenderer;
import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ChromaticAberrationClient implements ClientModInitializer {
	public static final String MOD_ID = "chromaticaberration";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	private static final AberrationRenderer RENDERER = new AberrationRenderer();

	public static AberrationRenderer renderer() {
		return RENDERER;
	}

	@Override
	public void onInitializeClient() {
		LOGGER.info("Chromatic aberration mod initialized");
	}
}
