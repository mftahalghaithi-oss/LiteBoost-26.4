package com.liteboost.mixin;

import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.block.entity.BlockEntityRenderDispatcher;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockEntityRenderDispatcher.class)
public class BlockEntityRenderMixin {
    @Inject(method = "get", at = @At("HEAD"), cancellable = true)
    private <E extends BlockEntity> void skipFarBlockEntities(E blockEntity, CallbackInfoReturnable<?> cir) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null && blockEntity.getPos() != null) {
            if (client.player.squaredDistanceTo(
                    blockEntity.getPos().getX(),
                    blockEntity.getPos().getY(),
                    blockEntity.getPos().getZ()) > 1024.0) {
                cir.setReturnValue(null);
            }
        }
    }
}
