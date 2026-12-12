package com.larpclient.module.impl;

import com.larpclient.module.Module;
import com.larpclient.module.ModuleCategory;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;

public class CoordsHudModule extends Module {
    private int tickCounter = 0;

    public CoordsHudModule() {
        super("Coords HUD", "X, Y, Z koordinatlarini ve yonunu gosterir.", ModuleCategory.HUD, true);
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
