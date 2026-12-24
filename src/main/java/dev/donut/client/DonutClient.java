package dev.donutclient;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public final class DonutClient implements ClientModInitializer {
    private static final String MOD_ID = "donututility";

    private static final KeyMapping.Category CATEGORY =
            KeyMapping.Category.register(
                    Identifier.fromNamespaceAndPath(MOD_ID, "main")
            );

    private static boolean hudEnabled = true;
    private static boolean panelEnabled = false;

    private static KeyMapping toggleHudKey;
    private static KeyMapping togglePanelKey;

    @Override
    public void onInitializeClient() {
        toggleHudKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.donututility.toggle_hud",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_F8,
                CATEGORY
        ));

        togglePanelKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.donututility.toggle_panel",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                CATEGORY
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleHudKey.consumeClick()) {
                hudEnabled = !hudEnabled;
            }

            while (togglePanelKey.consumeClick()) {
                panelEnabled = !panelEnabled;
            }
        });

        HudElementRegistry.addLast(
                Identifier.fromNamespaceAndPath(MOD_ID, "utility_hud"),
                (graphics, deltaTracker) -> {
                    if (!hudEnabled) {
                        return;
                    }

                    Minecraft client = Minecraft.getInstance();
                    if (client.player == null) {
                        return;
                    }

                    graphics.text(client.font, "DONUT UTILITY", 8, 8, 0xFFFFFFFF);
                    graphics.text(client.font, "F8  HUD: ON", 8, 20, 0xFFB8B8B8);

                    if (panelEnabled) {
                        graphics.text(client.font, "UTILITY PANEL", 8, 38, 0xFFFFFFFF);
                        graphics.text(client.font, "Client-side display only", 8, 50, 0xFFB8B8B8);
                        graphics.text(client.font, "No automation or server commands", 8, 62, 0xFFB8B8B8);
                    }
                }
        );
    }
}
