package com.dropmod;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DropModClient implements ClientModInitializer {
    public static final String MOD_ID = "dropmod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        LOGGER.info("Drop Mod (qq) yüklendi!");
    }
}