package com.example.crystalforest;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Cow;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Spider;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.levelgen.Heightmap;

public class ModContent {
    private static final List<Item> ITEMS = new ArrayList<>();

    public static final TreeGrower CRYSTAL_GROWER = new TreeGrower("crystal", Optional.empty(),
            Optional.of(ResourceKey.create(Registries.CONFIGURED_FEATURE, CrystalForest.id("crystal_tree"))),
            Optional.empty());

    public static final Block LOG = block("crystal_log", new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)));
    public static final Block PLANKS = block("crystal_planks", new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final Block LEAVES = block("crystal_leaves", new LeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).lightLevel(s -> 7)));
    public static final Block SAPLING = block("crystal_sapling", new SaplingBlock(CRYSTAL_GROWER, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING)));
    public static final Block CRYSTAL = block("crystal_block", new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.AMETHYST_BLOCK).lightLevel(s -> 12)));
    public static final Block BRICKS = block("crystal_bricks", new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICKS)));

    public static final Item SHARD = item("crystal_shard", new Item(new Item.Properties()));

    public static final EntityType<Shardling> SHARDLING = entity("shardling",
            EntityType.Builder.of(Shardling::new, MobCategory.MONSTER).sized(0.6F, 1.95F));
    public static final EntityType<CrystalStag> STAG = entity("crystal_stag",
            EntityType.Builder.of(CrystalStag::new, MobCategory.CREATURE).sized(0.9F, 1.4F));
    public static final EntityType<CrystalCrawler> CRAWLER = entity("crystal_crawler",
            EntityType.Builder.of(CrystalCrawler::new, MobCategory.MONSTER).sized(1.4F, 0.9F));

    private static Block block(String name, Block block) {
        Registry.register(BuiltInRegistries.BLOCK, CrystalForest.id(name), block);
        item(name, new BlockItem(block, new Item.Properties()));
        return block;
    }

    private static Item item(String name, Item item) {
        Registry.register(BuiltInRegistries.ITEM, CrystalForest.id(name), item);
        ITEMS.add(item);
        return item;
    }

    private static <T extends Entity> EntityType<T> entity(String name, EntityType.Builder<T> builder) {
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, CrystalForest.id(name), builder.build(name));
    }

    public static void init() {
        FabricDefaultAttributeRegistry.register(SHARDLING, Zombie.createAttributes());
        FabricDefaultAttributeRegistry.register(STAG, Cow.createAttributes());
        FabricDefaultAttributeRegistry.register(CRAWLER, Spider.createAttributes());

        SpawnPlacements.register(SHARDLING, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
        SpawnPlacements.register(STAG, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
        SpawnPlacements.register(CRAWLER, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);

        item("shardling_spawn_egg", new SpawnEggItem(SHARDLING, 0x3a2a6e, 0x7ff5ff, new Item.Properties()));
        item("crystal_stag_spawn_egg", new SpawnEggItem(STAG, 0xd8f6ff, 0xb46cff, new Item.Properties()));
        item("crystal_crawler_spawn_egg", new SpawnEggItem(CRAWLER, 0x1b1030, 0xff6ad5, new Item.Properties()));

        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, CrystalForest.id("main"), FabricItemGroup.builder()
                .icon(() -> new ItemStack(SHARD))
                .title(Component.translatable("itemGroup.crystalforest"))
                .displayItems((params, out) -> ITEMS.forEach(out::accept))
                .build());
    }
}
