package com.larpclient.gui;

import com.larpclient.LarpClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.options.OptionsScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.LiteralText;

public class CustomTitleScreen extends Screen {
    public CustomTitleScreen() {
        super(new LiteralText(LarpClient.NAME));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int startY = this.height / 2 - 42;
        int btnW = 148;
        int btnH = 20;
        int gap = 24;

        this.addButton(new ButtonWidget(centerX - btnW / 2, startY, btnW, btnH,
                new LiteralText("Singleplayer"),
                b -> this.client.openScreen(new SelectWorldScreen(this))));

        this.addButton(new ButtonWidget(centerX - btnW / 2, startY + gap, btnW, btnH,
                new LiteralText("Multiplayer"),
                b -> this.client.openScreen(new MultiplayerScreen(this))));

        this.addButton(new ButtonWidget(centerX - btnW / 2, startY + gap * 2 + 6, btnW, btnH,
                new LiteralText("Minecraft Settings"),
                b -> this.client.openScreen(new OptionsScreen(this, this.client.options))));

        this.addButton(new ButtonWidget(centerX - btnW / 2, startY + gap * 3 + 6, btnW, btnH,
                new LiteralText("Client"),
                b -> this.client.openScreen(new ClickGuiScreen(this))));

        this.addButton(new ButtonWidget(centerX - btnW / 2, startY + gap * 4 + 6, btnW, btnH,
                new LiteralText("Pack Hub"),
                b -> this.client.openScreen(new PackHubScreen(this))));

        this.addButton(new ButtonWidget(centerX - btnW / 2, startY + gap * 5 + 6, btnW, btnH,
                new LiteralText("Quit Game"),
                b -> this.client.scheduleStop()));
    }

    @Override
    public void render(MatrixStack matrices, int mouseX, int mouseY, float delta) {
        fill(matrices, 0, 0, this.width, this.height, 0xFF0B0B0D);
        for (int i = 0; i < 6; i++) {
            int waveX = (int) (i * 22 + Math.sin((System.currentTimeMillis() / 1200.0) + i) * 6);
            fill(matrices, waveX, 0, waveX + 10, this.height, 0x22FFFFFF);
            fill(matrices, this.width - waveX - 10, 0, this.width - waveX, this.height, 0x22FFFFFF);
        }

        drawCenteredString(matrices, this.textRenderer, LarpClient.NAME, this.width / 2, this.height / 2 - 74, 0xFFFFFFFF);

        String user = (this.client != null && this.client.getSession() != null)
                ? this.client.getSession().getUsername()
                : "Player";
        drawStringWithShadow(matrices, this.textRenderer, user, this.width - 110, 48, 0xFFDDDDDD);

        super.render(matrices, mouseX, mouseY, delta);
    }
}
