package local.plaincraft.height6000;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.dimension.DimensionType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class Height6000Patch implements ModInitializer {
    public static final String MOD_ID = "plaincraft_height_6000_patch";
    private static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    private static final int REQUIRED_Y_BITS = 14;

    @Override
    public void onInitialize() {
        int packedYBits = BlockPos.PACKED_Y_LENGTH;
        if (packedYBits < REQUIRED_Y_BITS) {
            throw new IllegalStateException("Height 6000 patch failed: BlockPos only has " + packedYBits + " Y bits");
        }

        LOGGER.warn(
                "Height 6000 experimental coordinate layout active: Y bits={}, supported dimension coordinates={}..{}",
                packedYBits,
                DimensionType.MIN_Y,
                DimensionType.MAX_Y
        );
        LOGGER.warn("Use a new world. Existing BlockPos long values may use the vanilla 26/26/12 layout.");
    }
}
