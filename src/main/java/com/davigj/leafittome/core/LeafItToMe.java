package com.davigj.leafittome.core;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.datamaps.RegisterDataMapTypesEvent;

import static com.davigj.leafittome.core.other.LITMDataMapUtil.DECAY_DATA;

@Mod(LeafItToMe.MOD_ID)
public class LeafItToMe {
    public static final String MOD_ID = "leafittome";

    public LeafItToMe(IEventBus bus, ModContainer container) {
        bus.addListener(this::registerDataMapTypes);
    }

    private void registerDataMapTypes(RegisterDataMapTypesEvent event) {
//        event.register(DECAY_DATA);
    }
}