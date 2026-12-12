package com.larpclient.module;

import com.larpclient.module.impl.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ModuleManager {
    private final List<Module> modules = new ArrayList<>();

    public void initDefaults() {
        if (!modules.isEmpty()) {
            return;
        }
        // PvP & Combat
        modules.add(new OldAnimationsModule());
        modules.add(new ViewmodelModule());
        modules.add(new ReachDisplayModule());
        modules.add(new ComboCounterModule());
        modules.add(new AutoClickerInfoModule());

        // Movement
        modules.add(new SprintToggleModule());
        modules.add(new TrailsModule());
        modules.add(new MotionBlurLiteModule());

        // Visuals & Sky
        modules.add(new ChinaHatModule());
        modules.add(new FullbrightModule());
        modules.add(new CustomSkyModule());
        modules.add(new FpsBoostModule());
        modules.add(new CrosshairPlusModule());
        modules.add(new NametagPlusModule());

        // HUD & Overlay
        modules.add(new FpsHudModule());
        modules.add(new CpsHudModule());
        modules.add(new KeystrokesHudModule());
        modules.add(new ArmorHudModule());
        modules.add(new PotionHudModule());
        modules.add(new CoordsHudModule());
        modules.add(new PingHudModule());
        modules.add(new DirectionHudModule());
        modules.add(new ArrayListHudModule());

        // Misc & Packs
        modules.add(new PackHubModule());
        modules.add(new FreelookInfoModule());
        modules.add(new TimeChangerModule());
        modules.add(new WeatherClearModule());
    }

    public List<Module> getModules() {
        return Collections.unmodifiableList(modules);
    }

    public List<Module> getByCategory(ModuleCategory category) {
        List<Module> result = new ArrayList<>();
        for (Module m : modules) {
            if (m.getCategory() == category) {
                result.add(m);
            }
        }
        return result;
    }

    public Module getByName(String name) {
        for (Module m : modules) {
            if (m.getName().equalsIgnoreCase(name)) {
                return m;
            }
        }
        return null;
    }
}
