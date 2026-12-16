package de.colorado.client;

import net.fabricmc.loader.api.FabricLoader;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Config {
    public static final String[] MODS = {"FPS", "CPS", "Keystrokes", "Koordinaten", "Ping", "ToggleSprint", "Zoom", "Fullbright"};
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("colorado.properties");
    private static final Properties P = new Properties();

    public static boolean on(String mod) {
        return Boolean.parseBoolean(P.getProperty(mod, mod.equals("Fullbright") ? "false" : "true"));
    }

    public static void toggle(String mod) {
        P.setProperty(mod, String.valueOf(!on(mod)));
        try (Writer w = Files.newBufferedWriter(FILE)) { P.store(w, "Colorado Client"); }
        catch (IOException e) { e.printStackTrace(); }
    }

    public static void load() {
        if (!Files.exists(FILE)) return;
        try (Reader r = Files.newBufferedReader(FILE)) { P.load(r); }
        catch (IOException e) { e.printStackTrace(); }
    }
}
