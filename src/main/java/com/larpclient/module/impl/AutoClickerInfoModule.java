package com.larpclient.module.impl;

import com.larpclient.module.Module;
import com.larpclient.module.ModuleCategory;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;

public class AutoClickerInfoModule extends Module {
    private int tickCounter = 0;

    public AutoClickerInfoModule() {
        super("Hitbox & Crit Info", "Kritik ve vurus zamanlamasi gostergesi.", ModuleCategory.COMBAT, false);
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
