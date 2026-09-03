package local.plaincraft.height6000.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Pseudo
@Mixin(targets = "dev.worldgen.tectonic.client.ConfigScreenBuilder", remap = false)
public abstract class TectonicConfigScreenBuilderMixin {
    private static final int PATCHED_MAX_Y = 6000;

    @ModifyConstant(
            method = "addButtons",
            constant = @Constant(intValue = 2032),
            require = 1,
            remap = false
    )
    private static int plaincraft$raiseTectonicMaxY(int originalMaximum) {
        return PATCHED_MAX_Y;
    }
}
