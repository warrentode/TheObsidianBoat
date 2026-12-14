package com.unrealdinnerbone.obsidianboat.mixin;

import com.unrealdinnerbone.obsidianboat.BoatUtil;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Desc;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;


@Mixin(Entity.class)
public abstract class EntityMixin {

    @Inject(target = @Desc(value = "lavaHurt"), at = @At("HEAD"), cancellable = true)
    private void obsidianboat$onLavaHurt(CallbackInfo ci) {
        if (BoatUtil.isImmune(obsidianboat$getSelf(this))) {
            ci.cancel();
        }
    }

    @Inject(target = @Desc(value = "isOnFire", ret = boolean.class), at = @At("HEAD"), cancellable = true)
    private void obsidianboat$onFire(CallbackInfoReturnable<Boolean> cir) {
        if (BoatUtil.isImmune(obsidianboat$getSelf(this))) {
            cir.setReturnValue(false);
        }
    }

    @Inject(target = @Desc(value = "lavaIgnite"), at = @At("HEAD"), cancellable = true)
    private void obsidianboat$onLavaIgnite(CallbackInfo ci) {
        if (BoatUtil.isImmune(obsidianboat$getSelf(this))) {
            ci.cancel();
        }
    }

    @Unique
    private static Entity obsidianboat$getSelf(Object instance) {
        return (Entity) instance;
    }
}