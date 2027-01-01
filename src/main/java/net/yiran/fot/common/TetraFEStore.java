package net.yiran.fot.common;

import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.neoforged.neoforge.energy.IEnergyStorage;
import net.yiran.fot.Config;
import se.mickelus.tetra.items.modular.IModularItem;

public class TetraFEStore implements IEnergyStorage {
    public static final String KEY = "FOT$energy";
    private static final String TAG_ENERGY = "energy";
    private static final String TAG_CAPACITY = "cap";
    // 重入保护
    private static final ThreadLocal<Boolean> COMPUTING = ThreadLocal.withInitial(() -> false);

    protected final ItemStack stack;

    public TetraFEStore(ItemStack stack) {
        this.stack = stack;
    }

    @Override
    public boolean canReceive() {
        return true;
    }

    @Override
    public int receiveEnergy(int maxReceive, boolean simulate) {
        int capacity = this.getMaxEnergyStored();
        int energy = this.getEnergyStored();
        int energyReceived = Math.max(0, Math.min(capacity - energy, Math.min(this.getMaxReceive(), maxReceive)));
        if (!simulate && energyReceived > 0) {
            this.setEnergyStored(energy + energyReceived);
        }
        return energyReceived;
    }

    @Override
    public int getEnergyStored() {
        CompoundTag tag = this.getTag();
        int energy = tag.getInt(TAG_ENERGY);
        return Math.max(0, tag.contains(TAG_CAPACITY) ? Math.min(energy, tag.getInt(TAG_CAPACITY)) : energy);
    }

    public void setEnergyStored(int energy) {
        int capacity = this.getMaxEnergyStored();
        this.persist(Math.max(0, Math.min(energy, capacity)), capacity);
    }

    @Override
    public int getMaxEnergyStored() {
        CompoundTag tag = this.getTag();
        if (!tag.contains(TAG_CAPACITY)) {
            this.recomputeCapacity();
            tag = this.getTag();
        }
        return Math.max(0, tag.getInt(TAG_CAPACITY));
    }

    public boolean refreshCapacity() {
        return this.recomputeCapacity();
    }

    private boolean recomputeCapacity() {
        if (COMPUTING.get()) {
            return false;
        }
        if (!(this.stack.getItem() instanceof IModularItem modularItem)) {
            return false;
        }
        COMPUTING.set(true);
        try {
            int capacity = modularItem.getEffectLevel(this.stack, FEItemEffects.FE_STORE);
            this.persist(Math.max(0, Math.min(this.getEnergyStored(), capacity)), capacity);
            return true;
        } finally {
            COMPUTING.set(false);
        }
    }

    // 仅读取，写入时由 CustomData.update 复制组件
    @SuppressWarnings("deprecation")
    private CompoundTag getTag() {
        return this.stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).getUnsafe().getCompound(KEY);
    }

    private void persist(int energy, int capacity) {
        if (this.stack.isEmpty()) {
            return;
        }
        CustomData.update(DataComponents.CUSTOM_DATA, this.stack, root -> {
            CompoundTag tag = root.getCompound(KEY);
            tag.putInt(TAG_ENERGY, energy);
            tag.putInt(TAG_CAPACITY, capacity);
            root.put(KEY, tag);
        });
    }

    public int getMaxReceive() {
        return Config.maxReceive.get();
    }

    //允许放电(提取能量)
    @Override
    public boolean canExtract() {
        return true;
    }

    @Override
    public int extractEnergy(int maxExtract, boolean simulate) {
        int energy = this.getEnergyStored();
        int energyExtracted = Math.min(energy, Math.min(this.getMaxReceive(), maxExtract));
        if (!simulate && energyExtracted > 0) {
            this.setEnergyStored(energy - energyExtracted);
        }
        return energyExtracted;
    }
}
