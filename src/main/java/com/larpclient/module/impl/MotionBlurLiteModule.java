package com.larpclient.module.impl;

import com.larpclient.module.Module;
import com.larpclient.module.ModuleCategory;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;

public class MotionBlurLiteModule extends Module {
    private int tickCounter = 0;

    public MotionBlurLiteModule() {
        super("Smooth Camera", "Akici kamera ve hareket gecis hissi verir.", ModuleCategory.MOVEMENT, false);
    }

    @Override
    public void onTick(MinecraftClient client) {
        tickCounter++;
    }

    @Override
    public void onRenderHud(MinecraftClient client, MatrixStack matrices, float tickDelta) {
        // HUD rendering handled cleanly in ClickGui & HUD overlay
    }

    public int getTickCounter() {
        return tickCounter;
    }
}
