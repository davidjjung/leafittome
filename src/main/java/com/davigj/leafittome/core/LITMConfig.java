package com.davigj.leafittome.core;

import net.neoforged.neoforge.common.ModConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

public class LITMConfig {
    public static class Common {

        Common (ModConfigSpec.Builder builder) {
        }
    }

    static final ModConfigSpec COMMON_SPEC;
    public static final LITMConfig.Common COMMON;


    static {
        final Pair<Common, ModConfigSpec> specPair = new ModConfigSpec.Builder().configure(LITMConfig.Common::new);
        COMMON_SPEC = specPair.getRight();
        COMMON = specPair.getLeft();
    }
}

