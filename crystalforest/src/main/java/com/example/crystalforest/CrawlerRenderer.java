package com.example.crystalforest;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.SpiderRenderer;
import net.minecraft.resources.ResourceLocation;


public class CrawlerRenderer extends SpiderRenderer<CrystalCrawler> {
    private static final ResourceLocation TEXTURE = CrystalForest.id("textures/entity/crystal_crawler.png");

    public CrawlerRenderer(EntityRendererProvider.Context context) { super(context); }

    @Override
    public ResourceLocation getTextureLocation(CrystalCrawler entity) { return TEXTURE; }
}
