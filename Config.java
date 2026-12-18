package pl.ultrafastplace;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class Config {
    private static final Path FILE = FabricLoader.getInstance()
            .getConfigDir().resolve("ultrafastplace.properties");

    private Config() {}

    public static void load() {
        if (!Files.exists(FILE)) {
            save();
            return;
        }
        Properties properties = new Properties();
        try (InputStream in = Files.newInputStream(FILE)) {
            properties.load(in);
            UltraFastPlaceClient.enabled = Boolean.parseBoolean(
                    properties.getProperty("enabled", "true"));
            int delay = Integer.parseInt(properties.getProperty("delayTicks", "0"));
            UltraFastPlaceClient.delayTicks = Math.max(0, Math.min(4, delay));
        } catch (IOException | NumberFormatException ignored) {
            UltraFastPlaceClient.enabled = true;
            UltraFastPlaceClient.delayTicks = 0;
        }
    }

    public static void save() {
        Properties properties = new Properties();
        properties.setProperty("enabled", Boolean.toString(UltraFastPlaceClient.enabled));
        properties.setProperty("delayTicks", Integer.toString(UltraFastPlaceClient.delayTicks));
        try {
            Files.createDirectories(FILE.getParent());
            try (OutputStream out = Files.newOutputStream(FILE)) {
                properties.store(out, "UltraFastPlace settings");
            }
        } catch (IOException ignored) {
            // The mod remains usable for this session if saving fails.
        }
    }
}
