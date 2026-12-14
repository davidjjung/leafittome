
package com.davigj.leafittome.core.mixin;

import com.davigj.leafittome.core.LITMConfig;
import com.teamabnormals.autumnity.client.particle.FallingMapleLeafParticle;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(FallingMapleLeafParticle.class)
public abstract class FallingMapleLeafParticleMixin extends TextureSheetParticle {
    @Mutable
    @Shadow
    @Final
    private float rotSpeed;

    protected FallingMapleLeafParticleMixin(ClientLevel p_108323_, double p_108324_, double p_108325_, double p_108326_) {
        super(p_108323_, p_108324_, p_108325_, p_108326_);
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void litm$handleFluids(CallbackInfo ci) {
        if (!this.isAlive() || !LITMConfig.CLIENT.mapleTweaks.get()) return;

        BlockPos.MutableBlockPos fluidPos = new BlockPos.MutableBlockPos(this.x, this.y - 0.001D, this.z);
        FluidState fluidState = this.level.getFluidState(fluidPos);

        if (fluidState.is(FluidTags.LAVA)) {
            this.level.addParticle(ParticleTypes.SMOKE, this.x, this.y, this.z,
                    (this.random.nextDouble() - 0.5D) * 0.01D, 0.03D,
                    (this.random.nextDouble() - 0.5D) * 0.01D);
            if (this.random.nextDouble() < 0.25D) {
                this.level.playLocalSound(this.x, this.y, this.z, SoundEvents.GENERIC_BURN,
                        SoundSource.BLOCKS, 0.12F, 3.0F, false);
            }
            this.remove();
        } else if (fluidState.is(FluidTags.WATER)) {
            Vec3 flow = fluidState.getFlow(this.level, fluidPos);
            this.yd = 0.0D;
            this.xd = this.xd * 0.85D + flow.x * 0.015D;
            this.zd = this.zd * 0.85D + flow.z * 0.015D;

            double surfaceY = fluidPos.getY() + fluidState.getHeight(this.level, fluidPos);
            double interpolatedY = this.y + (surfaceY - this.y) * 0.35D;
            this.setPos(this.x, interpolatedY, this.z);
            this.rotSpeed *= 0.94F;
            if (this.random.nextInt(3) == 0) this.age--;
        }
    }
}
