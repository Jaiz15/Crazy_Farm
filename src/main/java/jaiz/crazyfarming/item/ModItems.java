package jaiz.crazyfarming.item;

import jaiz.crazyfarming.CrazyFarming;
import jaiz.crazyfarming.block.ModBlocks;
import jaiz.crazyfarming.item.custom.WateringCanItem;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.component.type.FoodComponents;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

import java.util.function.Function;

public class ModItems {

    //Items
    public static final Item WATERING_CAN = registerItem("watering_can", WateringCanItem::new, new Item.Settings().maxCount(1));

    public static final Item ROTTEN_CARROT = registerItem("rotten_carrot", Item::new, new Item.Settings()
            .food(ModFoodComponents.ROTTEN_CARROT, ModConsumableComponents.ROTTEN_CROP));
    public static final Item SHRIVELED_CARROT = registerItem("shriveled_carrot",
            createBlockItemWithUniqueName(ModBlocks.CARROT_CROP),
            new Item.Settings().food(ModFoodComponents.SHRIVELED_CARROT));
    public static final Item BIG_CARROT = registerItem("big_carrot",
            createBlockItemWithUniqueName(ModBlocks.CARROT_CROP),
            new Item.Settings().food(ModFoodComponents.BIG_CARROT));
    public static final Item REGULAR_CARROT = registerItem("regular_carrot",
            createBlockItemWithUniqueName(ModBlocks.CARROT_CROP),
            new Item.Settings().food(ModFoodComponents.CARROT));


    public static final Item REGULAR_WHEAT_SEEDS = registerItem("regular_wheat_seeds",
            createBlockItemWithUniqueName(ModBlocks.WHEAT_CROP),
            new Item.Settings());

    public static final Item REGULAR_BEETROOT_SEEDS = registerItem("regular_beetroot_seeds",
            createBlockItemWithUniqueName(ModBlocks.BEETROOT_CROP),
            new Item.Settings());
    public static final Item REGULAR_WHEAT = registerItem("regular_wheat", Item::new, new Item.Settings());
    public static final Item ROTTEN_WHEAT = registerItem("rotten_wheat", Item::new, new Item.Settings());


    public static final Item ROTTEN_POTATO = registerItem("rotten_potato", Item::new, new Item.Settings()
            .food(ModFoodComponents.ROTTEN_POTATO, ModConsumableComponents.ROTTEN_CROP));
    public static final Item SHRIVELED_POTATO = registerItem("shriveled_potato",
            createBlockItemWithUniqueName(ModBlocks.POTATO_CROP),
            new Item.Settings().food(ModFoodComponents.SHRIVELED_POTATO));
    public static final Item BIG_POTATO = registerItem("big_potato",
            createBlockItemWithUniqueName(ModBlocks.POTATO_CROP),
            new Item.Settings().food(ModFoodComponents.BIG_POTATO));
    public static final Item REGULAR_POTATO = registerItem("regular_potato",
            createBlockItemWithUniqueName(ModBlocks.POTATO_CROP),
            new Item.Settings().food(ModFoodComponents.POTATO));

    public static final Item ROTTEN_BEETROOT = registerItem("rotten_beetroot", Item::new, new Item.Settings()
            .food(ModFoodComponents.ROTTEN_BEETROOT, ModConsumableComponents.ROTTEN_CROP));
    public static final Item SHRIVELED_BEETROOT = registerItem("shriveled_beetroot", Item::new, new Item.Settings()
            .food(ModFoodComponents.SHRIVELED_BEETROOT));
    public static final Item BIG_BEETROOT = registerItem("big_beetroot", Item::new, new Item.Settings()
            .food(ModFoodComponents.BIG_BEETROOT));
    public static final Item REGULAR_BEETROOT = registerItem("regular_beetroot", Item::new, new Item.Settings()
            .food(ModFoodComponents.BEETROOT));

    public static final Item FARMSOIL = registerBlockItem("farmsoil", ModBlocks.FARMSOIL);

    public static final Item SPRINKLER = registerBlockItem("sprinkler", ModBlocks.SPRINKLER);

    public static BlockItem registerBlockItem(String name, Block block) {
        return registerItem(name, settings -> new BlockItem(block, settings), new Item.Settings().useBlockPrefixedTranslationKey());
    }

    private static Function<Item.Settings, Item> createBlockItemWithUniqueName(Block block) {
        return settings -> new BlockItem(block, settings.useItemPrefixedTranslationKey());
    }

    public static <I extends Item> I registerItem(String name, Function<Item.Settings, I> factory, Item.Settings settings) {
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(CrazyFarming.MOD_ID, name));
        I item = factory.apply(settings.registryKey(key));

        if (item instanceof BlockItem blockItem) {
            blockItem.appendBlocks(Item.BLOCK_ITEMS, blockItem);
        }

        return Registry.register(Registries.ITEM, key, item);
    }

    public static Item registerItem(String id, Function<Item.Settings, Item> factory) {
        return registerItem(id, factory, new Item.Settings());
    }

    public static void registerModItems() {
        CrazyFarming.LOGGER.info("registering Mod Items for " +  CrazyFarming.MOD_ID);
    }
}

