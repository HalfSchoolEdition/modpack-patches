package io.github.halfschooledition.tidalclawssable.mixin;

import dev.ryanhcode.sable.companion.ClientSubLevelAccess;
import dev.ryanhcode.sable.companion.SableCompanion;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * Sable draws a hook on a sub-level in that sub-level's rotated frame, so the
 * player's end of the chain has to be converted into the same frame.
 */
@Mixin(targets = "com.github.L_Ender.cataclysm.client.render.entity.Tidal_Hook_Renderer")
public abstract class TidalHookRendererMixin {

    // The first subtract in render() is fromPos.subtract(entityPos).
    @Redirect(
            method = "render(Lcom/github/L_Ender/cataclysm/entity/projectile/Tidal_Hook_Entity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/phys/Vec3;subtract(Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;", ordinal = 0)
    )
    private Vec3 tidalclawssable$chainVector(Vec3 playerEnd, Vec3 hookPos) {
        ClientSubLevelAccess subLevel = SableCompanion.INSTANCE.getContainingClient(hookPos);
        if (subLevel != null) {
            playerEnd = subLevel.renderPose().transformPositionInverse(playerEnd);
        }
        return playerEnd.subtract(hookPos);
    }
}
