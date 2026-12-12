package com.larpclient.module.impl;

import com.larpclient.module.Module;
import com.larpclient.module.ModuleCategory;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;

public class CpsHudModule extends Module {
    private int tickCounter = 0;

    public CpsHudModule() {
        super("CPS Counter", "Saniye basina tiklama (CPS) sayacini gosterir.", ModuleCategory.HUD, true);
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
