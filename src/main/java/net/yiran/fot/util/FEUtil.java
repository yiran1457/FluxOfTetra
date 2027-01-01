package net.yiran.fot.util;

import net.minecraft.world.item.ItemStack;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.yiran.fot.Config;
import net.yiran.fot.common.TetraFEStore;

import java.util.Optional;

public class FEUtil {
    public static Optional<TetraFEStore> getTetraFEStore(ItemStack stack) {
        if (stack.isEmpty() || Config.notEnergyItems.get().contains(BuiltInRegistries.ITEM.getKey(stack.getItem()).toString())) {
            return Optional.empty();
        }
        if (stack.getCapability(Capabilities.EnergyStorage.ITEM) instanceof TetraFEStore store) {
            return Optional.of(store);
        }
        return Optional.empty();
    }
}
