package com.test.testmod.testtabs;

import com.test.testmod.TestMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import com.test.testmod.testitem.TestItem;

public class TestTabs {
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB,
            TestMod.MOD_ID);
    public static final RegistryObject<CreativeModeTab> TEST_TABS = TABS.register("test_tabs",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("item_group.test.test_tabs"))
                    .icon(() -> new ItemStack(TestItem.TEST_ITEM.get()))
                    .displayItems((params, output) -> {
                        output.accept(TestItem.TEST_ITEM.get());
                        output.accept(TestItem.TEST_BLOCK_ITEM.get());
                        output.accept(TestItem.TEST_HELMET.get());
                        output.accept(TestItem.TEST_CHESTPLATE.get());
                        output.accept(TestItem.TEST_LEGGINGS.get());
                        output.accept(TestItem.TEST_BOOTS.get());
                        output.accept(TestItem.TEST_PICKAXE.get());
                    })
                    .build());
}