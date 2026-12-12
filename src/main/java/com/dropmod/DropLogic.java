package com.dropmod;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;

public final class DropLogic {
    public static final int BUTTON_WIDTH = 64;
    public static final int BUTTON_HEIGHT = 20;
    public static final int GAP = 4;
    public static final String BUTTON_LABEL = "Hepsini At";

    private DropLogic() {
    }

    public static ButtonWidget createDropAllButton(HandledScreen<?> screen, int x, int y, ScreenHandler handler) {
        return ButtonWidget.builder(
                        Text.literal(BUTTON_LABEL),
                        button -> dropAllItems(MinecraftClient.getInstance(), handler)
                )
                .tooltip(Tooltip.of(Text.translatable("tooltip.dropmod.drop_all")))
                .dimensions(x, y, BUTTON_WIDTH, BUTTON_HEIGHT)
                .build();
    }

    public static int computeButtonX(int screenWidth, int screenX, int backgroundWidth) {
        int preferredX = screenX + backgroundWidth + GAP;
        return MathHelper.clamp(preferredX, GAP, Math.max(GAP, screenWidth - BUTTON_WIDTH - GAP));
    }

    public static int computeButtonY(int screenHeight, int screenY) {
        return MathHelper.clamp(screenY + GAP, GAP, Math.max(GAP, screenHeight - BUTTON_HEIGHT - GAP));
    }

    public static void dropAllItems(MinecraftClient client, ScreenHandler handler) {
        if (client.player == null || client.interactionManager == null || handler == null) {
            return;
        }

        for (Slot slot : handler.slots) {
            // Oyuncunun kendi envanterindeki slotlara dokunma
            if (slot.inventory == client.player.getInventory()) {
                continue;
            }
            if (slot.hasStack() && slot.canTakeItems(client.player)) {
                client.interactionManager.clickSlot(
                        handler.syncId,
                        slot.id,
                        1,
                        SlotActionType.THROW,
                        client.player
                );
            }
        }
    }
}