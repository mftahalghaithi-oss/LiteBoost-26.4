package com.liteboost.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockEntityRenderDispatcher.class)
public class BlockEntityRenderMixin {
    @Inject(method = "getRenderer", at = @At("HEAD"), cancellable = true)
    private <E extends BlockEntity> void skipFarBlockEntities(E blockEntity, CallbackInfoReturnable<?> cir) {
        Minecraft client = Minecraft.getInstance();
        if (client.player != null && blockEntity.getBlockPos() != null) {
            if (client.player.distanceToSqr(
                    blockEntity.getBlockPos().getX(),
                    blockEntity.getBlockPos().getY(),
                    blockEntity.getBlockPos().getZ()) > 1024.0) {
                cir.setReturnValue(null);
            }
        }
    }
}

