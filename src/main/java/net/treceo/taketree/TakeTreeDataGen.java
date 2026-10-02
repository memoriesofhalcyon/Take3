package net.treceo.taketree;

import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.treceo.taketree.datagen.ModModelProviderYa;

@EventBusSubscriber(modid = TakeTree.MODID)
public class TakeTreeDataGen {

    @SubscribeEvent
    public static void gatherClientData(GatherDataEvent.Client event){
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();

        generator.addProvider( true,new ModModelProviderYa(packOutput));


    }
}
