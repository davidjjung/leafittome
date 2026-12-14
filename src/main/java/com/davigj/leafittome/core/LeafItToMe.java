package com.davigj.leafittome.core;

import com.davigj.leafittome.core.other.LITMDataMapUtil;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.registries.datamaps.RegisterDataMapTypesEvent;

import static com.davigj.leafittome.core.other.LITMDataMapUtil.DECAY_DATA;

@Mod(LeafItToMe.MOD_ID)
public class LeafItToMe {
    public static final String MOD_ID = "leafittome";

    public LeafItToMe(IEventBus bus, ModContainer container) {
        bus.addListener(this::registerDataMapTypes);

        container.registerConfig(ModConfig.Type.CLIENT, LITMConfig.CLIENT_SPEC);
        container.registerConfig(ModConfig.Type.COMMON, LITMConfig.COMMON_SPEC);
    }

    public void registerDataMapTypes(RegisterDataMapTypesEvent event) {
        event.register(LITMDataMapUtil.DECAY_DATA);
    }

}