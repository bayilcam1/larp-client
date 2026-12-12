package com.larpclient.mixin;

import com.larpclient.LarpClient;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public class TitleScreenMixin {
    @Inject(method = "render", at = @At("TAIL"))
    private void onRenderTitle(MatrixStack matrices, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        TitleScreen screen = (TitleScreen) (Object) this;
        screen.drawString(net.minecraft.client.MinecraftClient.getInstance().textRenderer,
                LarpClient.CLIENT_NAME + " v" + LarpClient.CLIENT_VERSION + " [1.16.5 Fabric]",
                8, 8, 0xFF7CE8FF);
    }
}
