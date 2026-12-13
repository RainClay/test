package com.test.testmod.testitem;

import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import com.test.testmod.TestMod;
import com.test.testmod.utility.ModArmorMaterials;
import com.test.testmod.utility.ModToolTiers;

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
    public static final RegistryObject<Item> TEST_HELMET = ITEMS.register("test_helmet",
            () -> new ArmorItem(ModArmorMaterials.TEST_ARMOR, ArmorItem.Type.HELMET, new Item.Properties()));
    /** 盔甲不需要设置最大堆叠，别人已经设好了 */
    public static final RegistryObject<Item> TEST_CHESTPLATE = ITEMS.register("test_chestplate",
            () -> new ArmorItem(ModArmorMaterials.TEST_ARMOR, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> TEST_LEGGINGS = ITEMS.register("test_leggings",
            () -> new ArmorItem(ModArmorMaterials.TEST_ARMOR, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> TEST_BOOTS = ITEMS.register("test_boots",
            () -> new ArmorItem(ModArmorMaterials.TEST_ARMOR, ArmorItem.Type.BOOTS, new Item.Properties()));
    public static final RegistryObject<Item> TEST_SWORD = ITEMS.register("test_sword",
            () -> new SwordItem(ModToolTiers.TEST_ITEM, 10, -1.6F, new Item.Properties()));
}