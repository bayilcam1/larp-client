package com.larpclient.render;

import com.larpclient.LarpClient;
import com.larpclient.module.ModuleManager;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Matrix4f;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.opengl.GL11;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class TrailManager {
    private static final long MAX_AGE_MS = 950L;
    private static final int MAX_POINTS = 90;
    private final List<TrailPoint> points = new ArrayList<>();

    private static class TrailPoint {
        final Vec3d pos;
        final long createdAt;

        TrailPoint(Vec3d pos, long createdAt) {
            this.pos = pos;
            this.createdAt = createdAt;
        }
    }

    public void tick(MinecraftClient mc) {
        long now = System.currentTimeMillis();
        Iterator<TrailPoint> it = points.iterator();
        while (it.hasNext()) {
            if (now - it.next().createdAt > MAX_AGE_MS) {
                it.remove();
            }
        }

        if (LarpClient.MODULES == null || !LarpClient.MODULES.isEnabled("Trails")) {
            points.clear();
            return;
        }

        if (mc.player == null || mc.world == null) {
            points.clear();
            return;
        }

        Vec3d current = new Vec3d(mc.player.getX(), mc.player.getY() + 0.08, mc.player.getZ());
        if (points.isEmpty() || points.get(points.size() - 1).pos.squaredDistanceTo(current) > 0.0025) {
            points.add(new TrailPoint(current, now));
            if (points.size() > MAX_POINTS) {
                points.remove(0);
            }
        }
    }

    public void render(MatrixStack matrices, Camera camera) {
        if (LarpClient.MODULES == null || !LarpClient.MODULES.isEnabled("Trails")) {
            return;
        }
        if (points.size() < 2 || camera == null) {
            return;
        }

        long now = System.currentTimeMillis();
        Vec3d camPos = camera.getPos();
        float[] rgb = ModuleManager.TRAIL_COLORS[LarpClient.MODULES.trailColorIndex];

        RenderSystem.pushMatrix();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableTexture();
        RenderSystem.disableCull();
        RenderSystem.depthMask(false);

        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder buffer = tessellator.getBuffer();
        Matrix4f matrix = matrices.peek().getModel();

        buffer.begin(GL11.GL_TRIANGLE_STRIP, VertexFormats.POSITION_COLOR);
        for (TrailPoint pt : points) {
            float life = 1.0f - Math.min(1.0f, (now - pt.createdAt) / (float) MAX_AGE_MS);
            float alpha = life * 0.65f;
            float x = (float) (pt.pos.x - camPos.x);
            float y = (float) (pt.pos.y - camPos.y);
            float z = (float) (pt.pos.z - camPos.z);

            buffer.vertex(matrix, x, y, z).color(rgb[0], rgb[1], rgb[2], alpha).next();
            buffer.vertex(matrix, x, y + 0.34f * life, z).color(rgb[0], rgb[1], rgb[2], 0.05f).next();
        }
        tessellator.draw();

        RenderSystem.depthMask(true);
        RenderSystem.enableCull();
        RenderSystem.enableTexture();
        RenderSystem.disableBlend();
        RenderSystem.popMatrix();
    }
}
