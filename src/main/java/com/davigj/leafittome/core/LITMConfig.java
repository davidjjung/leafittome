package com.davigj.leafittome.core;

import net.neoforged.neoforge.common.ModConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

public class LITMConfig {
    public static class Common {
        public final ModConfigSpec.ConfigValue<Boolean> decayMap;
        public final ModConfigSpec.ConfigValue<Boolean> fullBlockSupport;

        Common (ModConfigSpec.Builder builder) {
            builder.push("common");
            decayMap = builder.comment("Leaves decay based on decay_groups.json").define("Decay datamap", true);
            fullBlockSupport = builder.comment("Leaves can support blocks like lanterns, torches, etc.").define("Full block support", true);
            builder.pop();
        }
    }

    public static class Client {
        public final ModConfigSpec.ConfigValue<Boolean> mapleTweaks;

        public Client(ModConfigSpec.Builder builder) {
            builder.push("client");
            mapleTweaks = builder.comment("Maple leaf particles from Autumnity ride water currents and burn in lava").define("Maple tweaks", true);
            builder.pop();
        }
    }

    public static final ModConfigSpec COMMON_SPEC;
    public static final LITMConfig.Common COMMON;
    static final ModConfigSpec CLIENT_SPEC;
    public static final LITMConfig.Client CLIENT;


    static {
        final Pair<Common, ModConfigSpec> specPair = new ModConfigSpec.Builder().configure(LITMConfig.Common::new);
        COMMON_SPEC = specPair.getRight();
        COMMON = specPair.getLeft();

        Pair<Client, ModConfigSpec> clientSpecPair = new ModConfigSpec.Builder().configure(Client::new);
        CLIENT_SPEC = clientSpecPair.getRight();
        CLIENT = clientSpecPair.getLeft();
    }
}

