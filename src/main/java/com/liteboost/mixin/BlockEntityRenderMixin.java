package com.liteboost.mixin;

import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class BlockEntityRenderMixin {
    @Inject(method = "runTick", at = @At("HEAD"))
    private void optimizeFrameTick(boolean renderLevel, CallbackInfo ci) {
        if (!renderLevel) {
            Thread.yield();
        }
    }
}

