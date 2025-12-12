package net.scottg.minecraftmod.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Item.Properties;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.scottg.minecraftmod.MinecraftMod;

public class ModItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MinecraftMod.MOD_ID);

    public static final DeferredItem<Item> TEST = ITEMS.registerSimpleItem("test");
    public static final DeferredItem<Item> BIG_TEST = ITEMS.registerItem("big_test",
            Item::new, new Properties());

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

}
