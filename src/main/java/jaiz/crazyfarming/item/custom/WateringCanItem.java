package jaiz.crazyfarming.item.custom;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BlocksAttacksComponent;
import net.minecraft.component.type.ConsumableComponent;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.Objects;

public class WateringCanItem extends Item {

    public WateringCanItem(Settings settings) {
        super(settings);
    }

    public ActionResult useOnBlock(ItemUsageContext context) {
        context.getWorld().playSound(context.getPlayer(), context.getBlockPos(), SoundEvents.ENTITY_BOAT_PADDLE_WATER, SoundCategory.BLOCKS, 1, 1);

        for (int i = 0; i < context.getWorld().getRandom().nextInt(8) + 5; i++) {
            context.getWorld().addParticleClient(ParticleTypes.FALLING_WATER,
                    context.getBlockPos().getX() + (context.getWorld().random.nextBetween(0, 10) * 0.1),
                    context.getBlockPos().getY() + 1,
                    context.getBlockPos().getZ() + (context.getWorld().random.nextBetween(0, 10) * 0.1),

                    (1) * 0.25f, -0.0025, (1) * 0.25f);
        }

        return ActionResult.SUCCESS_SERVER;
    }


}
