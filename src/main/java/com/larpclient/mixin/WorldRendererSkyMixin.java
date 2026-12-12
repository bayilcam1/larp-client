package com.larpclient.mixin;

import com.larpclient.LarpClient;
import com.larpclient.module.ModuleManager;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
public class WorldRendererSkyMixin {
    @Inject(method = "renderSky", at = @At("HEAD"), cancellable = true)
    private void onRenderSky(MatrixStack matrices, float tickDelta, CallbackInfo ci) {
        if (LarpClient.MODULES == null || !LarpClient.MODULES.isEnabled("Custom Sky")) {
            return;
        }
        float[] rgb = ModuleManager.SKY_THEME_COLORS[LarpClient.MODULES.skyThemeIndex];
        RenderSystem.clearColor(rgb[0], rgb[1], rgb[2], 1.0f);
        RenderSystem.clear(16384, false);
        ci.cancel();
    }

    @Inject(method = "render", at = @At("RETURN"))
    private void onRenderWorldReturn(
            MatrixStack matrices,
            float tickDelta,
            long limitTime,
            boolean renderBlockOutline,
            Camera camera,
            GameRenderer gameRenderer,
            LightmapTextureManager lightmapTextureManager,
            Matrix4f matrix4f,
            CallbackInfo ci
    ) {
        if (LarpClient.TRAILS != null) {
            LarpClient.TRAILS.render(matrices, camera);
        }
    }
}
