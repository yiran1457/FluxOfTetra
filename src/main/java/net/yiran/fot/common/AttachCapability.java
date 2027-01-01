package net.yiran.fot.common;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import se.mickelus.tetra.items.modular.IModularItem;

public class AttachCapability {
    public static void attach(RegisterCapabilitiesEvent event) {
        for (Item item : BuiltInRegistries.ITEM) {
            if (item instanceof IModularItem) {
                event.registerItem(Capabilities.EnergyStorage.ITEM, new TetraFEProvider(item), item);
            }
        }
    }
}
