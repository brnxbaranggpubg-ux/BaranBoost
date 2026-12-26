package com.baranboost;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import java.util.concurrent.ThreadLocalRandom;

public final class BaranBoostConfig {
    private static final Path FILE = FabricLoader.getInstance()
            .getConfigDir().resolve("baranboost.properties");

    private static boolean particleReduction = true;
    private static int particleReductionPercent = 50;

    private BaranBoostConfig() {}

    public static synchronized void load() {
        if (!Files.exists(FILE)) {
            save();
            return;
        }

        Properties properties = new Properties();
        try (InputStream input = Files.newInputStream(FILE)) {
            properties.load(input);
            particleReduction = Boolean.parseBoolean(
                    properties.getProperty("particleReduction", "true"));
            particleReductionPercent = parsePercent(
                    properties.getProperty("particleReductionPercent", "50"));
        } catch (IOException exception) {
            BaranBoostClient.LOGGER.error("Could not load BaranBoost config", exception);
        }
    }

    private static int parsePercent(String value) {
        try {
            return Math.max(0, Math.min(95, Integer.parseInt(value.trim())));
        } catch (NumberFormatException exception) {
            BaranBoostClient.LOGGER.warn("Invalid particleReductionPercent '{}'; using 50", value);
            return 50;
        }
    }

    public static synchronized void save() {
        Properties properties = new Properties();
        properties.setProperty("particleReduction", Boolean.toString(particleReduction));
        properties.setProperty("particleReductionPercent",
                Integer.toString(particleReductionPercent));
        try {
            Files.createDirectories(FILE.getParent());
            try (OutputStream output = Files.newOutputStream(FILE)) {
                properties.store(output, "BaranBoost client configuration");
            }
        } catch (IOException exception) {
            BaranBoostClient.LOGGER.error("Could not save BaranBoost config", exception);
        }
    }

    public static synchronized boolean isParticleReductionEnabled() {
        return particleReduction;
    }

    public static synchronized int getParticleReductionPercent() {
        return particleReductionPercent;
    }

    public static boolean shouldCancelParticle() {
        if (!isParticleReductionEnabled()) {
            return false;
        }
        int percent = getParticleReductionPercent();
        return percent > 0 && ThreadLocalRandom.current().nextInt(100) < percent;
    }

    public static synchronized void setParticleReduction(boolean enabled) {
        particleReduction = enabled;
        save();
    }

    public static synchronized void setParticleReductionPercent(int percent) {
        particleReductionPercent = Math.max(0, Math.min(95, percent));
        save();
    }

    public static synchronized boolean toggleParticleReduction() {
        particleReduction = !particleReduction;
        save();
        return particleReduction;
    }

    public static void applyProfile(String profile) {
        switch (profile.toLowerCase(java.util.Locale.ROOT)) {
            case "low" -> setParticleReductionPercent(85);
            case "balanced" -> setParticleReductionPercent(50);
            case "high" -> setParticleReductionPercent(20);
            default -> throw new IllegalArgumentException("Unknown profile: " + profile);
        }
        setParticleReduction(true);
    }
}
