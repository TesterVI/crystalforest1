package com.example.crystalforest;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.level.Level;

public class Shardling extends Zombie {
    public Shardling(EntityType<? extends Zombie> type, Level level) { super(type, level); }

    @Override
    protected boolean isSunSensitive() { return false; }
}
