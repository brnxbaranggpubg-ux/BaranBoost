package com.baranboost;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class BaranBoostConfig {
    private static final Path FILE = FabricLoader.getInstance()
            .getConfigDir().resolve("baranboost.properties");

    private static boolean particleReduction = true;

    private BaranBoostConfig() {}

    public static void load() {
        if (!Files.exists(FILE)) {
            save();
            return;
        }

        Properties properties = new Properties();
        try (InputStream input = Files.newInputStream(FILE)) {
            properties.load(input);
            particleReduction = Boolean.parseBoolean(
                    properties.getProperty("particleReduction", "true"));
        } catch (IOException exception) {
            BaranBoostClient.LOGGER.error("Could not load BaranBoost config", exception);
        }
    }

    public static void save() {
        Properties properties = new Properties();
        properties.setProperty("particleReduction", Boolean.toString(particleReduction));
        try {
            Files.createDirectories(FILE.getParent());
            try (OutputStream output = Files.newOutputStream(FILE)) {
                properties.store(output, "BaranBoost client configuration");
            }
        } catch (IOException exception) {
            BaranBoostClient.LOGGER.error("Could not save BaranBoost config", exception);
        }
    }

    public static boolean isParticleReductionEnabled() {
        return particleReduction;
    }

    public static void setParticleReduction(boolean enabled) {
        particleReduction = enabled;
        save();
    }

    public static boolean toggleParticleReduction() {
        setParticleReduction(!particleReduction);
        return particleReduction;
    }
}
