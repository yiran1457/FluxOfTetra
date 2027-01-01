package net.yiran.fot.common;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.yiran.fot.Config;
import se.mickelus.tetra.items.modular.IModularItem;

public class AttachCapability {
    public static void attach(RegisterCapabilitiesEvent event) {
        for (Item item : BuiltInRegistries.ITEM) {
            if (item instanceof IModularItem
                    && !Config.notEnergyItems.get().contains(BuiltInRegistries.ITEM.getKey(item).toString())) {
                event.registerItem(Capabilities.EnergyStorage.ITEM, new TetraFEProvider(item), item);
            }
        }
    }
}
