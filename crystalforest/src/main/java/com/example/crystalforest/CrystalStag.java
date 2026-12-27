package com.example.crystalforest;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Cow;
import net.minecraft.world.level.Level;

public class CrystalStag extends Cow {
    public CrystalStag(EntityType<? extends Cow> type, Level level) { super(type, level); }

    @Override
    public Cow getBreedOffspring(ServerLevel level, AgeableMob other) {
        return ModContent.STAG.create(level);
    }
}
