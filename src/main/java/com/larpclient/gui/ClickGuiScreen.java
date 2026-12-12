package com.larpclient.gui;

import com.larpclient.LarpClient;
import com.larpclient.module.Module;
import com.larpclient.module.ModuleManager;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.LiteralText;

import java.util.Locale;

public class ClickGuiScreen extends Screen {
    private final Screen parent;
    private TextFieldWidget searchField;
    private String query = "";

    public ClickGuiScreen(Screen parent) {
        super(new LiteralText("Larp Client Modules"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        this.buttons.clear();
        this.children.clear();

        int panelW = 390;
        int left = (this.width - panelW) / 2;
        int top = 22;

        this.searchField = new TextFieldWidget(this.textRenderer, left, top, panelW - 96, 20, new LiteralText("Search modules..."));
        this.searchField.setText(this.query);
        this.searchField.setChangedListener(text -> {
            this.query = text == null ? "" : text;
            this.init();
        });
        this.children.add(this.searchField);

        this.addButton(new ButtonWidget(left + panelW - 90, top, 90, 20,
                new LiteralText("Pack Hub"),
                b -> this.client.openScreen(new PackHubScreen(this))));

        int y = top + 26;
        String q = this.query.toLowerCase(Locale.ROOT).trim();
        for (Module m : LarpClient.MODULES.getModules()) {
            if (!q.isEmpty() && !m.getName().toLowerCase(Locale.ROOT).contains(q)) {
                continue;
            }
            final Module mod = m;
            String state = mod.isEnabled() ? "ON" : "OFF";
            this.addButton(new ButtonWidget(left + panelW - 56, y + 5, 50, 18,
                    new LiteralText(state),
                    b -> {
                        mod.toggle();
                        this.init();
                    }));

            String star = mod.isFavorite() ? "*" : "o";
            this.addButton(new ButtonWidget(left + panelW - 82, y + 5, 22, 18,
                    new LiteralText(star),
                    b -> {
                        mod.toggleFavorite();
                        this.init();
                    }));
            y += 32;
        }

        // Gokyuzu ve Trail tema secicileri
        int themeY = this.height - 82;
        String skyLabel = "Gokyuzu: " + ModuleManager.SKY_THEME_NAMES[LarpClient.MODULES.skyThemeIndex];
        this.addButton(new ButtonWidget(left, themeY, 190, 18, new LiteralText(skyLabel),
                b -> {
                    LarpClient.MODULES.cycleSkyTheme();
                    this.init();
                }));

        String trailLabel = "Trail Rengi: " + ModuleManager.TRAIL_COLOR_NAMES[LarpClient.MODULES.trailColorIndex];
        this.addButton(new ButtonWidget(left + 198, themeY, 192, 18, new LiteralText(trailLabel),
                b -> {
                    LarpClient.MODULES.cycleTrailColor();
                    this.init();
                }));

        // Viewmodel hizli ayar satiri
        int vmY = this.height - 54;
        this.addButton(new ButtonWidget(left, vmY, 56, 18, new LiteralText("X -"),
                b -> LarpClient.MODULES.vmOffsetX -= 0.05));
        this.addButton(new ButtonWidget(left + 60, vmY, 56, 18, new LiteralText("X +"),
                b -> LarpClient.MODULES.vmOffsetX += 0.05));
        this.addButton(new ButtonWidget(left + 124, vmY, 56, 18, new LiteralText("Y -"),
                b -> LarpClient.MODULES.vmOffsetY -= 0.05));
        this.addButton(new ButtonWidget(left + 184, vmY, 56, 18, new LiteralText("Y +"),
                b -> LarpClient.MODULES.vmOffsetY += 0.05));
        this.addButton(new ButtonWidget(left + 248, vmY, 68, 18, new LiteralText("Scale -"),
                b -> LarpClient.MODULES.vmScale = Math.max(0.5f, LarpClient.MODULES.vmScale - 0.05f)));
        this.addButton(new ButtonWidget(left + 320, vmY, 70, 18, new LiteralText("Scale +"),
                b -> LarpClient.MODULES.vmScale = Math.min(1.4f, LarpClient.MODULES.vmScale + 0.05f)));

        this.addButton(new ButtonWidget(left, this.height - 28, 90, 20,
                new LiteralText("Back"),
                b -> this.client.openScreen(this.parent)));
    }

    @Override
    public void render(MatrixStack matrices, int mouseX, int mouseY, float delta) {
        fill(matrices, 0, 0, this.width, this.height, 0xDD0B0B0D);

        int panelW = 390;
        int left = (this.width - panelW) / 2;
        int y = 48;
        String q = this.query.toLowerCase(Locale.ROOT).trim();

        for (Module m : LarpClient.MODULES.getModules()) {
            if (!q.isEmpty() && !m.getName().toLowerCase(Locale.ROOT).contains(q)) {
                continue;
            }
            int cardColor = m.isEnabled() ? 0xCC3B151A : 0xCC16161B;
            fill(matrices, left, y, left + panelW, y + 28, cardColor);
            drawStringWithShadow(matrices, this.textRenderer, m.getName(), left + 10, y + 4, 0xFFFFFFFF);
            drawStringWithShadow(matrices, this.textRenderer, m.getDescription(), left + 10, y + 15, 0xFFAAAAAA);
            y += 32;
        }

        String vmInfo = String.format("Viewmodel: X=%.2f  Y=%.2f  Scale=%.2f",
                LarpClient.MODULES.vmOffsetX, LarpClient.MODULES.vmOffsetY, LarpClient.MODULES.vmScale);
        drawStringWithShadow(matrices, this.textRenderer, vmInfo, left, this.height - 62, 0xFFDDDDDD);

        if (this.searchField != null) {
            this.searchField.render(matrices, mouseX, mouseY, delta);
        }
        super.render(matrices, mouseX, mouseY, delta);
    }
}
