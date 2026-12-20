package nopush.n2;

import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Files;
import java.nio.file.Path;

/** Przechowuje stan włącz/wyłącz moda (zapisywany w folderze config). */
public final class NoPushConfig {
    private static boolean enabled = true;

    private NoPushConfig() {}

    private static Path file() {
        return FabricLoader.getInstance().getConfigDir().resolve("nopush_n_2_.txt");
    }

    public static void load() {
        try {
            Path p = file();
            if (Files.exists(p)) {
                enabled = !Files.readString(p).trim().equals("off");
            }
        } catch (Exception ignored) {
        }
    }

    public static boolean isEnabled() {
        return enabled;
    }

    public static void setEnabled(boolean value) {
        enabled = value;
        try {
            Files.writeString(file(), value ? "on" : "off");
        } catch (Exception ignored) {
        }
    }
}
