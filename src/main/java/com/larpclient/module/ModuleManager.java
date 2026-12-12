package com.larpclient.module;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    private final List<Module> modules = new ArrayList<>();

    // Viewmodel ayarlari
    public double vmOffsetX = 0.0;
    public double vmOffsetY = -0.05;
    public double vmOffsetZ = 0.0;
    public float vmScale = 0.92f;

    // Gokyuzu & saat temalari: 0 = Mor Gece, 1 = Kizil Gunbatimi, 2 = Siyah Uzay, 3 = Buz Mavisi
    public int skyThemeIndex = 0;
    public static final String[] SKY_THEME_NAMES = {
        "Mor Gece",
        "Kizil Gunbatimi",
        "Siyah Uzay",
        "Buz Mavisi"
    };
    public static final float[][] SKY_THEME_COLORS = {
        {0.11f, 0.04f, 0.20f},
        {0.34f, 0.08f, 0.10f},
        {0.02f, 0.02f, 0.04f},
        {0.07f, 0.19f, 0.30f}
    };
    public static final long[] SKY_THEME_TIMES = {
        18000L,
        12750L,
        18000L,
        6000L
    };

    // Trail renk temalari: 0 = Kirmizi, 1 = Mor, 2 = Turkuaz, 3 = Beyaz
    public int trailColorIndex = 0;
    public static final String[] TRAIL_COLOR_NAMES = {
        "Kirmizi",
        "Mor",
        "Turkuaz",
        "Beyaz"
    };
    public static final float[][] TRAIL_COLORS = {
        {0.95f, 0.22f, 0.28f},
        {0.68f, 0.25f, 0.96f},
        {0.16f, 0.88f, 0.92f},
        {0.96f, 0.96f, 0.98f}
    };

    public ModuleManager() {
        modules.add(new Module("Viewmodel", "Birinci sahis el ve esya konum/olcek ayari", true));
        modules.add(new Module("Old Swing Animations", "Kilic savururken asagi inip yukari cikar", true));
        modules.add(new Module("Old Animations", "Equip ziplamasini azaltir ve klasik vurus hissi verir", true));
        modules.add(new Module("Trails", "Yururken arkanda renkli hareket izi cizer", true));
        modules.add(new Module("Custom Sky", "Gokyuzu rengini ve dunya saatini degistirir", true));
        modules.add(new Module("FPS Boost", "120 FPS sabitler ve bulutlari kapatir", true));
    }

    public List<Module> getModules() {
        return modules;
    }

    public Module getByName(String name) {
        for (Module m : modules) {
            if (m.getName().equalsIgnoreCase(name)) {
                return m;
            }
        }
        return null;
    }

    public boolean isEnabled(String name) {
        Module m = getByName(name);
        return m != null && m.isEnabled();
    }

    public void cycleSkyTheme() {
        skyThemeIndex = (skyThemeIndex + 1) % SKY_THEME_NAMES.length;
    }

    public void cycleTrailColor() {
        trailColorIndex = (trailColorIndex + 1) % TRAIL_COLOR_NAMES.length;
    }
}
