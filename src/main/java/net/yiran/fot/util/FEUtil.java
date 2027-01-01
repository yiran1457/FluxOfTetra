package net.yiran.fot.util;

import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.yiran.fot.common.TetraFEStore;

import java.util.Optional;

public class FEUtil {
    public static Optional<TetraFEStore> getTetraFEStore(ItemStack stack) {
        if (stack.getCapability(Capabilities.EnergyStorage.ITEM) instanceof TetraFEStore store) {
            return Optional.of(store);
        }
        return Optional.empty();
    }
}
