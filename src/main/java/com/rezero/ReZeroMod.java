package com.rezero;

import com.rezero.registry.ModItems;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ReZeroMod implements ModInitializer {
    public static final String MOD_ID = "rezero";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModItems.register();
        LOGGER.info("Re:Zero - Another World initialized.");
    }
}
