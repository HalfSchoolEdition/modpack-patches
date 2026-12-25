package io.github.halfschooledition.tidalclawssable.mixin;

import dev.ryanhcode.sable.companion.SableCompanion;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * A hook stuck in a Sable sub-level stores its position in the far-away plot.
 * Pull the player toward where the hook actually appears in the world.
 */
@Mixin(targets = "com.github.L_Ender.cataclysm.entity.projectile.Tidal_Hook_Entity")
public abstract class TidalHookMixin {

    // Matches only origin.position(); the owner's call is compiled against Player.
    @Redirect(
            method = "tick()V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;position()Lnet/minecraft/world/phys/Vec3;")
    )
    private Vec3 tidalclawssable$worldPosition(Entity hook) {
        return SableCompanion.INSTANCE.projectOutOfSubLevel(hook.level(), hook.position());
    }
}
