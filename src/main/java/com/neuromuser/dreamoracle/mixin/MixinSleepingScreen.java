package com.neuromuser.dreamoracle.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.SleepingChatScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Screen.class)
public abstract class MixinSleepingScreen {

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void suppressRender(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        if ((Screen)(Object)this instanceof SleepingChatScreen) {
            ci.cancel();
        }
    }

    @Inject(method = "renderBackground", at = @At("HEAD"), cancellable = true)
    private void suppressBackground(DrawContext context, CallbackInfo ci) {
        if ((Screen)(Object)this instanceof SleepingChatScreen) {
            ci.cancel();
        }
    }
}