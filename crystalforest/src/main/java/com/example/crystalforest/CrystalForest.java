package com.example.crystalforest;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.ResourceLocation;

public class CrystalForest implements ModInitializer {
    public static final String ID = "crystalforest";
    public static ResourceLocation id(String path) { return ResourceLocation.fromNamespaceAndPath(ID, path); }

    @Override
    public void onInitialize() { ModContent.init(); }
}
