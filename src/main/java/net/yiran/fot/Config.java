package net.yiran.fot;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.List;

public class Config {
    public static final ModConfigSpec SPEC;
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
    public static final ModConfigSpec.ConfigValue<Integer> forgeEnergy2Durability;
    public static final ModConfigSpec.ConfigValue<Integer> maxReceive;
    public static final ModConfigSpec.ConfigValue<List<? extends String>> notEnergyItems;

    static {
        forgeEnergy2Durability = BUILDER
                .comment("电量抵扣耐久的比例")
                .comment("default : 320")
                .define("ForgeEnergy2Durability", 320);
        maxReceive = BUILDER
                .comment("每次充放电的速率上限")
                .comment("default : 20000")
                .define("MaxReceive", 20000);
        notEnergyItems = BUILDER
                .comment("不附加电力的物品id")
                .defineListAllowEmpty("NotEnergyItems", ObjectArrayList::new, () -> "", o -> true);
        SPEC = BUILDER.build();
    }
}
