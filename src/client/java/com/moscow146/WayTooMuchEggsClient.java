package com.moscow146;

import com.moscow146.registries.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactories;
import net.minecraft.client.render.entity.FlyingItemEntityRenderer;

public class WayTooMuchEggsClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
        EntityRendererFactories.register(ModEntities.BULLET_EGG, FlyingItemEntityRenderer::new);
	}
}