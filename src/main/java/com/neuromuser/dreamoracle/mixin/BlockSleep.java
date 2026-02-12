package com.neuromuser.dreamoracle.mixin;

import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntity.class)
public abstract class BlockSleep {
    @Inject(method = "canResetTimeBySleeping", at = @At("HEAD"), cancellable = true)
    private void preventNightSkip(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(false);
    }
}