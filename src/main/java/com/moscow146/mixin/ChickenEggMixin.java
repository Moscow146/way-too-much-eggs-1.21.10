package com.moscow146.mixin;

import net.minecraft.entity.passive.ChickenEntity;
import net.minecraft.server.MinecraftServer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChickenEntity.class)
public class ChickenEggMixin {
    @Shadow
    public int eggLayTime;

    @Inject(at = @At("HEAD"), method = "tickMovement")
    private void init(CallbackInfo info) {
        if (this.eggLayTime > 20) {
            this.eggLayTime = 20;
        }
    }
}
