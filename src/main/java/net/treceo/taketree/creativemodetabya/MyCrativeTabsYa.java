package net.treceo.taketree.creativemodetabya;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.treceo.taketree.TakeTree;
import net.treceo.taketree.itemsya.ModItemsya;

import java.util.function.Supplier;

public class MyCrativeTabsYa {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TakeTree.MODID);

    public static final Supplier<CreativeModeTab> MY_MOD_STUFF_TAB = CREATIVE_MODE_TABS.register("my_mod_stuff_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItemsya.TEST_ITEM_TWO_YA.get()))
                    .title(Component.translatable("creativetab.taketree.my_mod_stuff"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItemsya.TEST_ITEM_TWO_YA);
                        output.accept(ModItemsya.TEST_ITEM_ONE_YA);

                    })



            .build());

    public static void register(IEventBus eventBus){
        CREATIVE_MODE_TABS.register(eventBus);
    }

}

