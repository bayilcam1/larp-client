package com.larpclient.gui;

import com.larpclient.LarpClient;
import com.larpclient.packhub.PackHubManager;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.LiteralText;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class PackHubScreen extends Screen {
    private final Screen parent;
    private List<File> packs;
    private int swordIdx = -1;
    private int enchantIdx = -1;
    private int skyIdx = -1;
    private int guiIdx = -1;
    private String statusText = ".zip packlerini .minecraft/larp_packhub klasorune at";

    public PackHubScreen(Screen parent) {
        super(new LiteralText("Pack Hub"));
        this.parent = parent;
    }

    private String labelFor(int idx) {
        if (packs == null || idx < 0 || idx >= packs.size()) {
            return "Yok";
        }
        return packs.get(idx).getName();
    }

    private File fileFor(int idx) {
        if (packs == null || idx < 0 || idx >= packs.size()) {
            return null;
        }
        return packs.get(idx);
    }

    private int nextIdx(int current) {
        if (packs == null || packs.isEmpty()) return -1;
        int next = current + 1;
        return next >= packs.size() ? -1 : next;
    }

    @Override
    protected void init() {
        this.buttons.clear();
        this.packs = LarpClient.PACK_HUB.listHubPacks();

        int panelW = 360;
        int left = (this.width - panelW) / 2;
        int y = 52;

        this.addButton(new ButtonWidget(left, y, panelW, 20,
                new LiteralText("Kilic Packi: " + labelFor(swordIdx)),
                b -> {
                    swordIdx = nextIdx(swordIdx);
                    this.init();
                }));

        this.addButton(new ButtonWidget(left, y + 26, panelW, 20,
                new LiteralText("Enchant (Glint) Packi: " + labelFor(enchantIdx)),
                b -> {
                    enchantIdx = nextIdx(enchantIdx);
                    this.init();
                }));

        this.addButton(new ButtonWidget(left, y + 52, panelW, 20,
                new LiteralText("Gokyuzu Packi: " + labelFor(skyIdx)),
                b -> {
                    skyIdx = nextIdx(skyIdx);
                    this.init();
                }));

        this.addButton(new ButtonWidget(left, y + 78, panelW, 20,
                new LiteralText("GUI Packi: " + labelFor(guiIdx)),
                b -> {
                    guiIdx = nextIdx(guiIdx);
                    this.init();
                }));

        this.addButton(new ButtonWidget(left, y + 114, panelW, 22,
                new LiteralText("Secilen Parcalardan Pack Olustur"),
                b -> {
                    try {
                        int count = LarpClient.PACK_HUB.buildMixedPack(
                                fileFor(swordIdx),
                                fileFor(enchantIdx),
                                fileFor(skyIdx),
                                fileFor(guiIdx)
                        );
                        statusText = "Olusturuldu: resourcepacks/" + PackHubManager.GENERATED_PACK_NAME + " (" + count + " dosya)";
                    } catch (IOException ex) {
                        statusText = "Hata: " + ex.getMessage();
                    }
                }));

        this.addButton(new ButtonWidget(left, y + 142, 110, 20,
                new LiteralText("Listeyi Yenile"),
                b -> this.init()));

        this.addButton(new ButtonWidget(left + panelW - 90, y + 142, 90, 20,
                new LiteralText("Back"),
                b -> this.client.openScreen(this.parent)));
    }

    @Override
    public void render(MatrixStack matrices, int mouseX, int mouseY, float delta) {
        fill(matrices, 0, 0, this.width, this.height, 0xEE0B0B0D);
        drawCenteredString(matrices, this.textRenderer, "Pack Hub - Parca Secici", this.width / 2, 24, 0xFFFFFFFF);
        drawCenteredString(matrices, this.textRenderer, statusText, this.width / 2, 232, 0xFFCCCCCC);
        super.render(matrices, mouseX, mouseY, delta);
    }
}
