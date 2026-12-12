package com.larpclient;

import com.larpclient.gui.ClickGuiScreen;
import com.larpclient.module.ModuleManager;
import com.larpclient.packhub.PackHubManager;
import com.larpclient.render.TrailManager;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.options.CloudRenderMode;
import org.lwjgl.glfw.GLFW;

public class LarpClient implements ClientModInitializer {
    public static final String NAME = "Larp Client";
    public static ModuleManager MODULES;
    public static PackHubManager PACK_HUB;
    public static TrailManager TRAILS;
    private static boolean rightShiftWasDown = false;

    @Override
    public void onInitializeClient() {
        MODULES = new ModuleManager();
        PACK_HUB = new PackHubManager();
        PACK_HUB.ensureFolders();
        TRAILS = new TrailManager();
    }

    public static void tickKeybinds() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.getWindow() == null) return;
        long handle = mc.getWindow().getHandle();
        boolean down = GLFW.glfwGetKey(handle, GLFW.GLFW_KEY_RIGHT_SHIFT) == GLFW.GLFW_PRESS;
        if (down && !rightShiftWasDown && mc.currentScreen == null) {
            mc.openScreen(new ClickGuiScreen(null));
        }
        rightShiftWasDown = down;

        if (MODULES != null && MODULES.isEnabled("FPS Boost") && mc.options != null) {
            mc.options.maxFps = 120;
            mc.options.cloudRenderMode = CloudRenderMode.OFF;
        }

        if (TRAILS != null) {
            TRAILS.tick(mc);
        }
    }
}
