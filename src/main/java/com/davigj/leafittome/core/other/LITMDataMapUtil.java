
package com.davigj.leafittome.core.other;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.conditions.ConditionalOps;
import net.neoforged.neoforge.registries.datamaps.DataMapType;

import java.util.List;

public class LITMDataMapUtil {
    public record DecayGroupData(List<ResourceLocation> trees, List<ResourceLocation> logs) {
        public static final Codec<DecayGroupData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.list(ResourceLocation.CODEC).fieldOf("trees").forGetter(DecayGroupData::trees),
                ConditionalOps.decodeListWithElementConditions(ResourceLocation.CODEC).optionalFieldOf("logs", List.of()).forGetter(DecayGroupData::logs)
        ).apply(instance, DecayGroupData::new));
    }

    public static final DataMapType<Block, DecayGroupData> DECAY_DATA = DataMapType.builder(
            ResourceLocation.fromNamespaceAndPath("leafittome", "decay_groups"), Registries.BLOCK, DecayGroupData.CODEC
    ).synced(DecayGroupData.CODEC, false).build();
}
