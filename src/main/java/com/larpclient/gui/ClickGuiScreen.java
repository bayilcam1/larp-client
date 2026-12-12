package com.larpclient.gui;

import com.larpclient.LarpClient;
import com.larpclient.module.Module;
import com.larpclient.module.ModuleCategory;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.LiteralText;

import java.util.List;

public class ClickGuiScreen extends Screen {
    private ModuleCategory selectedCategory = ModuleCategory.COMBAT;

    public ClickGuiScreen() {
        super(new LiteralText(LarpClient.CLIENT_NAME + " Menu"));
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void render(MatrixStack matrices, int mouseX, int mouseY, float delta) {
        this.renderBackground(matrices);

        int panelX = 30;
        int panelY = 25;
        int panelW = this.width - 60;
        int panelH = this.height - 50;

        // Main dark card
        fill(matrices, panelX, panelY, panelX + panelW, panelY + panelH, 0xE614161F);
        // Header bar
        fill(matrices, panelX, panelY, panelX + panelW, panelY + 26, 0xFF1E2230);
        drawStringWithShadow(matrices, this.textRenderer,
                LarpClient.CLIENT_NAME + " v" + LarpClient.CLIENT_VERSION + "  |  Sag Shift: Menu",
                panelX + 12, panelY + 9, 0xFF7CE8FF);

        // Category tabs on left
        int tabX = panelX + 10;
        int tabY = panelY + 36;
        int tabW = 125;
        int tabH = 22;

        for (ModuleCategory category : ModuleCategory.values()) {
            boolean active = (category == selectedCategory);
            int bg = active ? 0xFF2B6CB0 : 0xFF1B1F2C;
            int fg = active ? 0xFFFFFFFF : 0xFFB0B8C8;
            fill(matrices, tabX, tabY, tabX + tabW, tabY + tabH, bg);
            drawStringWithShadow(matrices, this.textRenderer, category.getDisplayName(), tabX + 8, tabY + 7, fg);
            tabY += 26;
        }

        // Module list on right
        int listX = panelX + 148;
        int listY = panelY + 36;
        int listW = panelW - 160;
        int rowH = 22;

        List<Module> mods = LarpClient.getInstance().getModuleManager().getByCategory(selectedCategory);
        for (int i = 0; i < mods.size(); i++) {
            Module mod = mods.get(i);
            int y = listY + i * (rowH + 4);
            if (y + rowH > panelY + panelH - 10) {
                break;
            }
            boolean hovered = mouseX >= listX && mouseX <= listX + listW && mouseY >= y && mouseY <= y + rowH;
            int rowBg = mod.isEnabled() ? (hovered ? 0xFF1F4E3D : 0xFF18382C) : (hovered ? 0xFF252A3A : 0xFF1B1F2B);
            fill(matrices, listX, y, listX + listW, y + rowH, rowBg);

            String status = mod.isEnabled() ? "[ACIK]" : "[KAPALI]";
            int statusColor = mod.isEnabled() ? 0xFF55FF99 : 0xFFFF6B6B;

            drawStringWithShadow(matrices, this.textRenderer, mod.getName(), listX + 8, y + 7, 0xFFFFFFFF);
            drawStringWithShadow(matrices, this.textRenderer, status, listX + listW - 56, y + 7, statusColor);
        }

        super.render(matrices, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            int panelX = 30;
            int panelY = 25;
            int panelW = this.width - 60;
            int panelH = this.height - 50;

            int tabX = panelX + 10;
            int tabY = panelY + 36;
            int tabW = 125;
            int tabH = 22;

            for (ModuleCategory category : ModuleCategory.values()) {
                if (mouseX >= tabX && mouseX <= tabX + tabW && mouseY >= tabY && mouseY <= tabY + tabH) {
                    selectedCategory = category;
                    return true;
                }
                tabY += 26;
            }

            int listX = panelX + 148;
            int listY = panelY + 36;
            int listW = panelW - 160;
            int rowH = 22;

            List<Module> mods = LarpClient.getInstance().getModuleManager().getByCategory(selectedCategory);
            for (int i = 0; i < mods.size(); i++) {
                Module mod = mods.get(i);
                int y = listY + i * (rowH + 4);
                if (y + rowH > panelY + panelH - 10) {
                    break;
                }
                if (mouseX >= listX && mouseX <= listX + listW && mouseY >= y && mouseY <= y + rowH) {
                    mod.toggle();
                    return true;
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        // GLFW_KEY_RIGHT_SHIFT = 344
        if (keyCode == 344) {
            this.onClose();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }
}
