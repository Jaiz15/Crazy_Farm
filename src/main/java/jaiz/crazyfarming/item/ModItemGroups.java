package jaiz.crazyfarming.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {
    public static final ItemGroup FARM_GROUP = Registry.register(Registries.ITEM_GROUP, Identifier.of(jaiz.crazyfarming.CrazyFarming.MOD_ID, "farm"),
            FabricItemGroup.builder().displayName(Text.translatable("itemgroup.farm"))
                    .icon(() -> new ItemStack(Items.CARROT.asItem())).entries((displayContext, entries) -> {
                        // things go here
                        entries.add(ModItems.WATERING_CAN);
                        entries.add(ModItems.SPRINKLER);
                        entries.add(ModItems.FARMSOIL);
                        entries.add(ModItems.SHRIVELED_CARROT);
                        entries.add(ModItems.REGULAR_CARROT);
                        entries.add(ModItems.BIG_CARROT);
                        entries.add(ModItems.ROTTEN_CARROT);
                        entries.add(ModItems.SHRIVELED_POTATO);
                        entries.add(ModItems.REGULAR_POTATO);
                        entries.add(ModItems.BIG_POTATO);
                        entries.add(ModItems.ROTTEN_POTATO);
                        entries.add(ModItems.REGULAR_BEETROOT_SEEDS);
                        entries.add(ModItems.SHRIVELED_BEETROOT);
                        entries.add(ModItems.REGULAR_BEETROOT);
                        entries.add(ModItems.BIG_BEETROOT);
                        entries.add(ModItems.ROTTEN_BEETROOT);
                        entries.add(ModItems.REGULAR_WHEAT_SEEDS);
                        entries.add(ModItems.REGULAR_WHEAT);
                        entries.add(ModItems.ROTTEN_WHEAT);

                    }).build());

    public static void registerItemGroups() {
    }
}
