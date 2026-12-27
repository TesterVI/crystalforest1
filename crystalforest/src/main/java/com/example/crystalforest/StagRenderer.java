package com.example.crystalforest;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.CowRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.animal.Cow;

public class StagRenderer extends CowRenderer {
    private static final ResourceLocation TEXTURE = CrystalForest.id("textures/entity/crystal_stag.png");

    public StagRenderer(EntityRendererProvider.Context context) { super(context); }

    @Override
    public ResourceLocation getTextureLocation(Cow entity) { return TEXTURE; }
}
