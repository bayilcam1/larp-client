package com.larpclient.mixin;

import com.larpclient.LarpClient;
import net.minecraft.client.Keyboard;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Keyboard.class)
public class KeyboardMixin {
    @Inject(method = "onKey", at = @At("HEAD"))
    private void onKeyPress(long window, int key, int scancode, int action, int modifiers, CallbackInfo ci) {
        // action 1 = press, GLFW_KEY_RIGHT_SHIFT = 344
        if (action == 1 && key == 344) {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client != null && client.currentScreen == null && client.player != null) {
                LarpClient.getInstance().openClickGui(client);
            }
        }
    }
}
