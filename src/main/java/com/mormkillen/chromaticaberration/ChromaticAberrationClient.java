package com.mormkillen.chromaticaberration;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.ResourceType;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.mormkillen.chromaticaberration.client.AberrationRenderer;

public class ChromaticAberrationClient implements ClientModInitializer {
	public static final String MOD_ID = "chromaticaberration";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	private static final AberrationRenderer RENDERER = new AberrationRenderer();

	public static AberrationRenderer renderer() {
		return RENDERER;
	}

	@Override
	public void onInitializeClient() {
		// Recreate the post shader after a resource reload (F3+T),
		// otherwise the old GL program would keep stale shader code.
		ResourceManagerHelper.get(ResourceType.CLIENT_RESOURCES).registerReloadListener(new SimpleSynchronousResourceReloadListener() {
			@Override
			public Identifier getFabricId() {
				return new Identifier(MOD_ID, "shader_reload");
			}

			@Override
			public void reload(ResourceManager manager) {
				RENDERER.onResourceReload();
			}
		});



		LOGGER.info("Chromatic aberration mod initialized");
	}
}

