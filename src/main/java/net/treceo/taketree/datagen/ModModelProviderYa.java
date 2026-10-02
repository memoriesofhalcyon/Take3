package net.treceo.taketree.datagen;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;
import net.treceo.taketree.TakeTree;
import net.treceo.taketree.itemsya.ModItemsya;

public class ModModelProviderYa extends ModelProvider {

    public ModModelProviderYa(PackOutput output) {

        super(output, TakeTree.MODID);

    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels){

        itemModels.generateFlatItem(ModItemsya.TEST_ITEM_TWO_YA.get(), ModelTemplates.FLAT_ITEM);
    }
}
