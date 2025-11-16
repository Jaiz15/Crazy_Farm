package jaiz.crazyfarming.block;

import jaiz.crazyfarming.CrazyFarming;
import jaiz.crazyfarming.block.custom.*;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.MapColor;
import net.minecraft.block.enums.NoteBlockInstrument;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

import java.util.function.Function;

public class ModBlocks {

    //Main Bits

    public static final Block CARROT_CROP = registerBlock("carrot_crop",
            CarrotCropBlock::new, Block.Settings.copy(Blocks.CARROTS));

    public static final Block POTATO_CROP = registerBlock("potato_crop",
            PotatoCropBlock::new, Block.Settings.copy(Blocks.POTATOES));

    public static final Block WHEAT_CROP = registerBlock("wheat_crop",
            WheatCropBlock::new, AbstractBlock.Settings.create()
                    .mapColor(MapColor.DARK_GREEN)
                    .noCollision()
                    .ticksRandomly()
                    .breakInstantly()
                    .sounds(BlockSoundGroup.CROP)
                    .pistonBehavior(PistonBehavior.DESTROY));

    public static final Block BEETROOT_CROP = registerBlock("beetroot_crop",
            BeetrootCropBlock::new, Block.Settings.copy(Blocks.BEETROOTS));

    public static final Block FARMSOIL = registerBlock("farmsoil",
            FarmSoilBlock::new, Block.Settings.copy(Blocks.FARMLAND));

    public static final Block SPRINKLER = registerBlock("sprinkler",
            SprinklerBlock::new,
            AbstractBlock.Settings.create()
                    .mapColor(MapColor.ORANGE)
                    .nonOpaque()
                    .instrument(NoteBlockInstrument.IRON_XYLOPHONE)
                    .strength(5.0F, 6.0F)
                    .sounds(BlockSoundGroup.COPPER_GRATE));


    public static <B extends Block> B registerBlock(String name, Function<AbstractBlock.Settings, B> factory, AbstractBlock.Settings settings) {
        RegistryKey<Block> key = RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(CrazyFarming.MOD_ID, name));
        B block = factory.apply(settings.registryKey(key));

        return Registry.register(Registries.BLOCK, key, block);
    }

    public static void registerModBlocks() {
        CrazyFarming.LOGGER.info("Registering ModBlocks for " + CrazyFarming.MOD_ID);
    }

}
