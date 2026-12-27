package com.example.crystalforest;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.renderer.RenderType;

public class CrystalForestClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BlockRenderLayerMap.INSTANCE.putBlock(ModContent.SAPLING, RenderType.cutout());
        EntityRendererRegistry.register(ModContent.SHARDLING, ShardlingRenderer::new);
        EntityRendererRegistry.register(ModContent.STAG, StagRenderer::new);
        EntityRendererRegistry.register(ModContent.CRAWLER, CrawlerRenderer::new);
    }
}
