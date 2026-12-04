package com.example.vampirehelper.mixin;

import com.example.vampirehelper.VampireSlayerFeature;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.UUID;

@Mixin(Entity.class)
public abstract class EntityGlowMixin {

    @Shadow
    public abstract UUID getUUID();

    @Inject(method = "isCurrentlyGlowing", at = @At("HEAD"), cancellable = true)
    private void onIsCurrentlyGlowing(CallbackInfoReturnable<Boolean> cir) {
        if (VampireSlayerFeature.HIGHLIGHTED_ICHORS.contains(this.getUUID())) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "getTeamColor", at = @At("HEAD"), cancellable = true)
    private void onGetTeamColor(CallbackInfoReturnable<Integer> cir) {
        if (VampireSlayerFeature.HIGHLIGHTED_ICHORS.contains(this.getUUID())) {
            cir.setReturnValue(0xFF0000);
        }
    }
}
