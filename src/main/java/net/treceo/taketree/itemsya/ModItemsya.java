package net.treceo.taketree.itemsya;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.treceo.taketree.TakeTree;
import net.treceo.taketree.itemsya.customsya.TCorpPropaganda;

public class ModItemsya {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(TakeTree.MODID);

    public static final DeferredItem<Item> TEST_ITEM_TWO_YA = ITEMS.registerSimpleItem("testitemtwoya");

    public static final DeferredItem<Item> TEST_ITEM_ONE_YA = ITEMS.registerItem("testitemoneya",
            properties -> new TCorpPropaganda(properties.enchantable(1)));

    public static void register(IEventBus eventBus){ITEMS.register(eventBus);}


}
