package com.baranboost;

import com.mojang.brigadier.arguments.BoolArgumentType;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.argument;
import static net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.literal;

public final class BaranBoostClient implements ClientModInitializer {
    public static final String MOD_ID = "baranboost";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private KeyBinding toggleKey;

    @Override
    public void onInitializeClient() {
        BaranBoostConfig.load();

        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.baranboost.toggle_particles",
                GLFW.GLFW_KEY_O,
                "category.baranboost"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.wasPressed()) {
                boolean enabled = BaranBoostConfig.toggleParticleReduction();
                if (client.player != null) {
                    client.player.sendMessage(Text.literal(
                            "§b[BaranBoost] §fParticle reduction: " + (enabled ? "§aON" : "§cOFF")), true);
                }
            }
        });

        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) ->
                dispatcher.register(literal("baranboost")
                        .executes(context -> {
                            boolean enabled = BaranBoostConfig.toggleParticleReduction();
                            context.getSource().sendFeedback(Text.literal(
                                    "BaranBoost particle reduction: " + (enabled ? "ON" : "OFF")));
                            return 1;
                        })
                        .then(literal("particles")
                                .then(argument("enabled", BoolArgumentType.bool())
                                        .executes(context -> {
                                            boolean enabled = BoolArgumentType.getBool(context, "enabled");
                                            BaranBoostConfig.setParticleReduction(enabled);
                                            context.getSource().sendFeedback(Text.literal(
                                                    "BaranBoost particle reduction: " + (enabled ? "ON" : "OFF")));
                                            return 1;
                                        })))));
        LOGGER.info("BaranBoost initialized. Particle reduction: {}",
                BaranBoostConfig.isParticleReductionEnabled());
    }
}
