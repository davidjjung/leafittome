package com.davigj.leafittome.core.mixin;

import com.davigj.leafittome.core.other.LITMDataMapUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.fml.ModList;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.OptionalInt;

import static com.davigj.leafittome.core.other.LITMDataMapUtil.DECAY_DATA;

@Mixin(LeavesBlock.class)
public class LeavesBlockMixin {
    @Shadow
    @Final
    public static IntegerProperty DISTANCE;

    @Inject(method = "getBlockSupportShape", at = @At("HEAD"), cancellable = true)
    private void getShape(BlockState p_54456_, BlockGetter p_54457_, BlockPos p_54458_, CallbackInfoReturnable<VoxelShape> cir) {
        cir.setReturnValue(Shapes.block());
    }

//    @Inject(method = "getOptionalDistanceAt", at = @At("HEAD"), cancellable = true)
//    private static void etOptionalDistanceAt(BlockState state, CallbackInfoReturnable<OptionalInt> cir) {
//        Holder<Block> holder = state.getBlockHolder();
//        LITMDataMapUtil.DecayGroupData data = holder.getData(DECAY_DATA);
//
//        if (data != null) {
//            for (LITMDataMapUtil.DecayGroupData.BlockData blockData : data.blocks()) {
//                if (!ModList.get().isLoaded(blockData.modLoaded())) continue;
//                ResourceLocation id = ResourceLocation.tryParse(blockData.block());
//                if (id == null) continue;
//                Block block = BuiltInRegistries.BLOCK.get(id);
//                if (block == state.getBlock()) {
//                    if (block.defaultBlockState().hasProperty(DISTANCE)) {
//                        cir.setReturnValue(OptionalInt.of(state.getValue(DISTANCE)));
//                    } else {
//                        cir.setReturnValue(OptionalInt.of(0));
//                    }
//                }
//            }
//            cir.setReturnValue(OptionalInt.of(7));
//        }
//    }
}
