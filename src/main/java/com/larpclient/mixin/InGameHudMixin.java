package com.larpclient.mixin;

import com.larpclient.LarpClient;
import com.larpclient.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public class InGameHudMixin {
    @Inject(method = "render", at = @At("TAIL"))
    private void onRender(MatrixStack matrices, float tickDelta, CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();
        LarpClient.getInstance().onHudRender(client, matrices, tickDelta);

        if (client != null && client.player != null && !client.options.hudHidden) {
            int y = 6;
            client.textRenderer.drawWithShadow(matrices,
                    LarpClient.CLIENT_NAME + " v" + LarpClient.CLIENT_VERSION,
                    6, y, 0xFF7CE8FF);
            y += 11;

            for (Module m : LarpClient.getInstance().getModuleManager().getModules()) {
                if (m.isEnabled() && "ArrayList".equals(m.getName())) {
                    int listY = 6;
                    for (Module active : LarpClient.getInstance().getModuleManager().getModules()) {
                        if (active.isEnabled()) {
                            int w = client.textRenderer.getWidth(active.getName());
                            int screenW = client.getWindow().getScaledWidth();
                            client.textRenderer.drawWithShadow(matrices, active.getName(),
                                    screenW - w - 6, listY, 0xFFA5F3FC);
                            listY += 10;
                        }
                    }
                }
            }
        }
    }
}
