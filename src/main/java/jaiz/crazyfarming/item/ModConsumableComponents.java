package jaiz.crazyfarming.item;


import net.minecraft.component.type.ConsumableComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.consume.ApplyEffectsConsumeEffect;

import static net.minecraft.component.type.ConsumableComponents.food;

public class ModConsumableComponents {

    public static final ConsumableComponent ROTTEN_CROP = food()
            .consumeEffect(new ApplyEffectsConsumeEffect(new StatusEffectInstance(
                    StatusEffects.NAUSEA, 120, 1), 1.0F))
            .build();

}
