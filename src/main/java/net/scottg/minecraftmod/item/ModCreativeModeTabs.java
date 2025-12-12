package net.scottg.minecraftmod.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.scottg.minecraftmod.MinecraftMod;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MinecraftMod.MOD_ID);

    public static Supplier<CreativeModeTab> MODTAB =
            CREATIVE_MODE_TABS.register("modtab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.minecraftmod.modtab"))
                    .icon(() -> new ItemStack(ModItems.TEST.get()))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.TEST);
                        output.accept(ModItems.BIG_TEST);
                    })
                    .build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
