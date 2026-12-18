package com.example.mimichat.mixin;

import com.example.mimichat.BoryaTaskController;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Prevents the companion's shelter routine from taking control away from an
 * explicitly assigned task during rain. The shelter goal is not removed; it
 * resumes normally as soon as the priority task ends or the rain stops.
 */
@Mixin(targets = "net.donila.friend.task.Shelter")
public abstract class BoryaShelterMixin {
    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    private void mimichat$keepPriorityTaskDuringRain(@Coerce Object companion, CallbackInfo ci) {
        if (companion instanceof Entity entity
                && entity.getWorld().isRaining()
                && BoryaTaskController.hasPriorityTask(entity)) {
            ci.cancel();
        }
    }
}
