package io.github.halfschooledition.subterroussable.mixin;

import dev.ryanhcode.sable.companion.SableCompanion;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Position;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * Lucent glass and lucent glass panes share this renderer. It draws a second glow layer
 * only when the camera is close to the block. On a Sable sub-level the block position is
 * in the far-away plot, so the vanilla distance check always fails.
 */
@Mixin(targets = "net.hecco.subterrous.definition.block.entity.renderer.LucentGlassRenderer")
public abstract class LucentGlassRendererMixin {

    @Redirect(
            method = "render(Lnet/hecco/subterrous/definition/block/entity/LucentGlassBlockEntity;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;II)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/phys/Vec3;closerThan(Lnet/minecraft/core/Position;D)Z")
    )
    private boolean subterroussable$closerThan(Vec3 blockCenter, Position camera, double distance) {
        return SableCompanion.INSTANCE.distanceSquaredWithSubLevels(
                Minecraft.getInstance().level, blockCenter, camera) < distance * distance;
    }
}
