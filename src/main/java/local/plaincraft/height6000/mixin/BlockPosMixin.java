package local.plaincraft.height6000.mixin;

import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(BlockPos.class)
public abstract class BlockPosMixin {
    private static final int PACKING_HORIZONTAL_LIMIT = 16_000_000;

    @ModifyConstant(method = "<clinit>", constant = @Constant(intValue = 30_000_000), require = 1)
    private static int plaincraft$allocateMoreBitsToY(int originalLimit) {
        return PACKING_HORIZONTAL_LIMIT;
    }
}
