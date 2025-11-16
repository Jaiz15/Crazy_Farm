package jaiz.crazyfarming.datagen;

import jaiz.crazyfarming.item.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.client.data.BlockStateModelGenerator;
import net.minecraft.client.data.ItemModelGenerator;
import net.minecraft.client.data.Models;

public class ModModelProvider extends FabricModelProvider {

    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ModItems.SHRIVELED_CARROT, Models.GENERATED);
        itemModelGenerator.register(ModItems.BIG_CARROT, Models.GENERATED);
        itemModelGenerator.register(ModItems.ROTTEN_CARROT, Models.GENERATED);
        itemModelGenerator.register(ModItems.REGULAR_CARROT, Models.GENERATED);
        itemModelGenerator.register(ModItems.SHRIVELED_POTATO, Models.GENERATED);
        itemModelGenerator.register(ModItems.BIG_POTATO, Models.GENERATED);
        itemModelGenerator.register(ModItems.ROTTEN_POTATO, Models.GENERATED);
        itemModelGenerator.register(ModItems.REGULAR_POTATO, Models.GENERATED);
        itemModelGenerator.register(ModItems.SHRIVELED_BEETROOT, Models.GENERATED);
        itemModelGenerator.register(ModItems.BIG_BEETROOT, Models.GENERATED);
        itemModelGenerator.register(ModItems.ROTTEN_BEETROOT, Models.GENERATED);
        itemModelGenerator.register(ModItems.REGULAR_BEETROOT, Models.GENERATED);
        itemModelGenerator.register(ModItems.REGULAR_BEETROOT_SEEDS, Models.GENERATED);
        itemModelGenerator.register(ModItems.REGULAR_WHEAT_SEEDS, Models.GENERATED);
        itemModelGenerator.register(ModItems.REGULAR_WHEAT, Models.GENERATED);
        itemModelGenerator.register(ModItems.ROTTEN_WHEAT, Models.GENERATED);

    }
}
