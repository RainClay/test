package com.test.testmod.testitem;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import com.test.testmod.TestMod;
import com.test.testmod.tools.ModToolTiers;

public class TestItem {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, TestMod.MOD_ID);
    public static final RegistryObject<Item> TEST_ITEM = ITEMS.register("test_item",
            (() -> new Item(new Item.Properties())));
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS,
            TestMod.MOD_ID);
    public static final DeferredRegister<Item> BLOCKS_ITEM = DeferredRegister.create(ForgeRegistries.ITEMS,
            TestMod.MOD_ID);

    public static final RegistryObject<Block> TEST_BLOCK = BLOCKS.register("test_block",
            (() -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(5, 6)
                    .requiresCorrectToolForDrops())));
    public static final RegistryObject<Item> TEST_BLOCK_ITEM = BLOCKS_ITEM.register("test_block_item",
            (() -> new BlockItem(TEST_BLOCK.get(), new Item.Properties())));
    public static final RegistryObject<Item> TEST_PICKAXE = ITEMS.register("test_pickaxe",
            () -> new PickaxeItem(
                    ModToolTiers.TEST_ITEM,
                    1,
                    -2.8F,
                    new Item.Properties()));
}