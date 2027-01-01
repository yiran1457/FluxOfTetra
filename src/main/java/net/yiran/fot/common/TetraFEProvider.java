package net.yiran.fot.common;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.ICapabilityProvider;
import net.neoforged.neoforge.energy.IEnergyStorage;
import net.yiran.fot.Config;

public class TetraFEProvider implements ICapabilityProvider<ItemStack, Void, IEnergyStorage> {
    private final String key;

    public TetraFEProvider(Item item) {
        this.key = BuiltInRegistries.ITEM.getKey(item).toString();
    }

    @Override
    public IEnergyStorage getCapability(ItemStack stack, Void context) {
        return Config.notEnergyItems.get().contains(this.key) ? null : new TetraFEStore(stack);
    }
}
