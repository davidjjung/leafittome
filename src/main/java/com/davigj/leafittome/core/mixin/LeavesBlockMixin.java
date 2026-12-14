package com.davigj.leafittome.core.mixin;

import com.davigj.leafittome.core.LITMConfig;
import com.davigj.leafittome.core.other.LITMDataMapUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.OptionalInt;

import static com.davigj.leafittome.core.other.LITMDataMapUtil.DECAY_DATA;
import static net.minecraft.world.level.block.LeavesBlock.PERSISTENT;

@Mixin(LeavesBlock.class)
public class LeavesBlockMixin {
    @Inject(method = "getBlockSupportShape", at = @At("HEAD"), cancellable = true)
    private void getShape(BlockState p_54456_, BlockGetter p_54457_, BlockPos p_54458_, CallbackInfoReturnable<VoxelShape> cir) {
        if (!LITMConfig.COMMON_SPEC.isLoaded() || !LITMConfig.COMMON.fullBlockSupport.get()) return;
        cir.setReturnValue(Shapes.block());
    }

    @Inject(method = "updateDistance", at = @At("HEAD"), cancellable = true)
    private static void updateDistance(BlockState state, LevelAccessor level, BlockPos pos, CallbackInfoReturnable<BlockState> cir) {
        LITMDataMapUtil.DecayGroupData data = state.getBlock().builtInRegistryHolder().getData(DECAY_DATA);
        if (data == null) return;

        cir.setReturnValue(litm$unbeleafable(state, level, pos));
    }

    @Inject(method = "updateShape", at = @At("HEAD"), cancellable = true)
    private void updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level, BlockPos pos, BlockPos neighborPos, CallbackInfoReturnable<BlockState> cir) {
        LITMDataMapUtil.DecayGroupData data = state.getBlock().builtInRegistryHolder().getData(DECAY_DATA);
        if (data == null) return;

        if (state.getValue(LeavesBlock.WATERLOGGED)) {
            level.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }

        level.scheduleTick(pos, state.getBlock(), 1);
        cir.setReturnValue(state);
    }

    @Inject(method = "isRandomlyTicking", at = @At("HEAD"), cancellable = true)
    private void isRandomlyTicking(BlockState state, CallbackInfoReturnable<Boolean> cir) {
        if (!LITMConfig.COMMON_SPEC.isLoaded() || !LITMConfig.COMMON.decayMap.get()) return;
        if (state.getBlock().builtInRegistryHolder().getData(DECAY_DATA) != null) {
            cir.setReturnValue(!state.getValue(PERSISTENT));
        }
    }

    @Inject(method = "randomTick", at = @At("HEAD"), cancellable = true)
    private void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random, CallbackInfo ci) {
        if (state.getBlock().builtInRegistryHolder().getData(DECAY_DATA) == null) return;

        BlockState updated = litm$unbeleafable(state, level, pos);

        if (!updated.equals(state)) {
            level.setBlock(pos, updated, 3);
            ci.cancel();
        }
    }

    private static BlockState litm$unbeleafable(BlockState state, LevelAccessor level, BlockPos pos) {
        LITMDataMapUtil.DecayGroupData data = state.getBlock().builtInRegistryHolder().getData(DECAY_DATA);

        if (data == null || !LITMConfig.COMMON.decayMap.get()) return state;

        int distance = LeavesBlock.DECAY_DISTANCE;

        for (Direction direction : Direction.values()) {
            BlockState nextDoor = level.getBlockState(pos.relative(direction));
            Block blockNextDoor = nextDoor.getBlock();

            OptionalInt neighborDistance = LeavesBlock.getOptionalDistanceAt(nextDoor);
            ResourceLocation neighborId = BuiltInRegistries.BLOCK.getKey(blockNextDoor);

            if (neighborDistance.isPresent()) {
                LITMDataMapUtil.DecayGroupData neighborData = blockNextDoor.builtInRegistryHolder().getData(DECAY_DATA);

                if ((neighborData != null && neighborData.trees().stream().anyMatch(data.trees()::contains))) {
                    distance = Math.min(distance, neighborDistance.getAsInt() + 1);
                }
            }

            if (data.logs().contains(neighborId)) {
                distance = 1;
            }

            if (distance == 1) break;
        }

        return state.setValue(LeavesBlock.DISTANCE, distance);
    }
}
