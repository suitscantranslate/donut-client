package dev.donut.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Milestone 1: minimal entrypoint proving the mod loads. */
public class DonutClient implements ClientModInitializer {
    public static final String MOD_ID = "donut-client";
    public static final String NAME = "DONUT CLIENT";
    private static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        String version = FabricLoader.getInstance()
                .getModContainer(MOD_ID)
                .map(c -> c.getMetadata().getVersion().getFriendlyString())
                .orElse("unknown");
        LOGGER.info("{} v{} loaded (Milestone 1).", NAME, version);
    }
}
