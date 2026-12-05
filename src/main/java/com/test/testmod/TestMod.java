package com.test.testmod;

import com.test.testmod.testitem.TestItem;
import com.test.testmod.testtabs.TestTabs;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(TestMod.MOD_ID)
public class TestMod {
    public static final String MOD_ID = "test"; // 定义modid

    public TestMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        TestItem.ITEMS.register(bus);
        TestItem.BLOCKS.register(bus);
        TestItem.BLOCKS_ITEM.register(bus);
        TestTabs.TABS.register(bus);
        ;
    }
}
