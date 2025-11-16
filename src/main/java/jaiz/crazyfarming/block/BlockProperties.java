package jaiz.crazyfarming.block;

import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.IntProperty;

public class BlockProperties {
    public static final IntProperty HYDRATION = IntProperty.of("hydration", 0, 4);

    public static final IntProperty CROP_STAGES = IntProperty.of("stage", 0, 10);

    public static final IntProperty SPRINKLER = IntProperty.of("sprinkler", 1, 5);

    public static final BooleanProperty COMPOSTED = BooleanProperty.of("composted");

}
