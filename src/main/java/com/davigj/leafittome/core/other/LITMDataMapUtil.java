package com.davigj.leafittome.core.other;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.datamaps.DataMapType;

import java.util.List;

public class LITMDataMapUtil {
    public record DecayGroupData(List<BlockData> blocks) {
        public static final Codec<DecayGroupData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.list(BlockData.CODEC).fieldOf("blocks").forGetter(DecayGroupData::blocks)
        ).apply(instance, DecayGroupData::new));

        public record BlockData(String block, String modLoaded) {
            public static final Codec<BlockData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                    Codec.STRING.fieldOf("block").forGetter(BlockData::block),
                    Codec.STRING.optionalFieldOf("mod_loaded", "minecraft").forGetter(BlockData::modLoaded)
            ).apply(instance, BlockData::new));
        }
    }

    public static final DataMapType<Block, DecayGroupData> DECAY_DATA = DataMapType.builder(
            ResourceLocation.fromNamespaceAndPath("leafittome", "decay_groups"), Registries.BLOCK, DecayGroupData.CODEC
    ).build();
}
