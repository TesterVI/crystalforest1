package com.example.crystalforest;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ZombieRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.monster.Zombie;

public class ShardlingRenderer extends ZombieRenderer {
    private static final ResourceLocation TEXTURE = CrystalForest.id("textures/entity/shardling.png");

    public ShardlingRenderer(EntityRendererProvider.Context context) { super(context); }

    @Override
    public ResourceLocation getTextureLocation(Zombie entity) { return TEXTURE; }
}
