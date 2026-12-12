package com.larpclient.module;

public enum ModuleCategory {
    COMBAT("Combat & PvP"),
    MOVEMENT("Movement"),
    VISUAL("Visuals & Sky"),
    HUD("HUD & Overlay"),
    MISC("Misc & Packs");

    private final String displayName;

    ModuleCategory(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
