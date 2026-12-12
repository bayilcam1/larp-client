package com.larpclient;

import com.larpclient.gui.ClickGuiScreen;
import com.larpclient.module.Module;
import com.larpclient.module.ModuleManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;

public class LarpClient {
    public static final String CLIENT_NAME = "Larp Client";
    public static final String CLIENT_VERSION = "4.0.0";

    private static LarpClient instance;
    private final ModuleManager moduleManager;
    private long lastTickTime = System.currentTimeMillis();
    private float deltaTime = 0.016f;
    private int cps = 0;
    private long lastClickMs = 0L;

    public LarpClient() {
        instance = this;
        this.moduleManager = new ModuleManager();
    }

    public static LarpClient getInstance() {
        if (instance == null) {
            instance = new LarpClient();
        }
        return instance;
    }

    public void init() {
        moduleManager.initDefaults();
    }

    public void onClientTick(MinecraftClient client) {
        long now = System.currentTimeMillis();
        deltaTime = Math.min(0.1f, Math.max(0.001f, (now - lastTickTime) / 1000.0f));
        lastTickTime = now;

        if (now - lastClickMs > 1000L && cps > 0) {
            cps = Math.max(0, cps - 1);
        }

        for (Module mod : moduleManager.getModules()) {
            if (mod.isEnabled()) {
                mod.onTick(client);
            }
        }
    }

    public void onHudRender(MinecraftClient client, MatrixStack matrices, float tickDelta) {
        if (client == null || client.player == null || client.options.hudHidden) {
            return;
        }
        for (Module mod : moduleManager.getModules()) {
            if (mod.isEnabled()) {
                mod.onRenderHud(client, matrices, tickDelta);
            }
        }
    }

    public void onAttackClick() {
        long now = System.currentTimeMillis();
        lastClickMs = now;
        cps++;
    }

    public void openClickGui(MinecraftClient client) {
        if (client != null) {
            client.openScreen(new ClickGuiScreen());
        }
    }

    public ModuleManager getModuleManager() {
        return moduleManager;
    }

    public float getDeltaTime() {
        return deltaTime;
    }

    public int getCps() {
        return cps;
    }
}
