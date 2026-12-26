package com.baranboost;

import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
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
                            "[BaranBoost] Particle reduction: "
                                    + (enabled ? "ON" : "OFF")
                                    + " (" + BaranBoostConfig.getParticleReductionPercent() + "%)"), true);
                }
            }
        });

        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) ->
                dispatcher.register(literal("baranboost")
                        .executes(context -> {
                            sendStatus(context.getSource());
                            return 1;
                        })
                        .then(literal("toggle").executes(context -> {
                            boolean enabled = BaranBoostConfig.toggleParticleReduction();
                            context.getSource().sendFeedback(Text.literal(
                                    "BaranBoost particle reduction: " + (enabled ? "ON" : "OFF")));
                            return 1;
                        }))
                        .then(literal("particles")
                                .then(argument("enabled", BoolArgumentType.bool())
                                        .executes(context -> {
                                            boolean enabled = BoolArgumentType.getBool(context, "enabled");
                                            BaranBoostConfig.setParticleReduction(enabled);
                                            context.getSource().sendFeedback(Text.literal(
                                                    "BaranBoost particle reduction: "
                                                            + (enabled ? "ON" : "OFF")));
                                            return 1;
                                        })))
                        .then(literal("chance")
                                .then(argument("percent", IntegerArgumentType.integer(0, 95))
                                        .executes(context -> {
                                            int percent = IntegerArgumentType.getInteger(context, "percent");
                                            BaranBoostConfig.setParticleReductionPercent(percent);
                                            context.getSource().sendFeedback(Text.literal(
                                                    "BaranBoost particle reduction chance: " + percent + "%"));
                                            return 1;
                                        })))
                        .then(literal("profile")
                                .then(literal("low").executes(context -> applyProfile(context.getSource(), "low")))
                                .then(literal("balanced").executes(context -> applyProfile(context.getSource(), "balanced")))
                                .then(literal("high").executes(context -> applyProfile(context.getSource(), "high"))))));

        LOGGER.info("BaranBoost initialized. Particle reduction: {}, chance: {}%",
                BaranBoostConfig.isParticleReductionEnabled(),
                BaranBoostConfig.getParticleReductionPercent());
    }

    private static int applyProfile(
            net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource source,
            String profile) {
        BaranBoostConfig.applyProfile(profile);
        source.sendFeedback(Text.literal("BaranBoost profile applied: " + profile
                + " (" + BaranBoostConfig.getParticleReductionPercent() + "% particle reduction)"));
        return 1;
    }

    private static void sendStatus(
            net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource source) {
        source.sendFeedback(Text.literal("BaranBoost | particle reduction: "
                + (BaranBoostConfig.isParticleReductionEnabled() ? "ON" : "OFF")
                + " | chance: " + BaranBoostConfig.getParticleReductionPercent() + "%"));
    }
}
