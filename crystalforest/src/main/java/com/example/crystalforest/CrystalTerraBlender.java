package com.example.crystalforest;

import com.mojang.datafixers.util.Pair;
import java.util.function.Consumer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Climate;
import terrablender.api.Region;
import terrablender.api.RegionType;
import terrablender.api.Regions;
import terrablender.api.TerraBlenderApi;

public class CrystalTerraBlender implements TerraBlenderApi {
    public static final ResourceKey<Biome> CRYSTAL_FOREST =
            ResourceKey.create(Registries.BIOME, CrystalForest.id("crystal_forest"));

    @Override
    public void onTerraBlenderInitialized() {
        Regions.register(new Region(CrystalForest.id("overworld"), RegionType.OVERWORLD, 3) {
            @Override
            public void addBiomes(Registry<Biome> registry, Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper) {
                this.addModifiedVanillaOverworldBiomes(mapper, b -> {
                    b.replaceBiome(Biomes.FOREST, CRYSTAL_FOREST);
                    b.replaceBiome(Biomes.BIRCH_FOREST, CRYSTAL_FOREST);
                });
            }
        });
    }
}
