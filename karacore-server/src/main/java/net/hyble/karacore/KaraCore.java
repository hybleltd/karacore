package net.hyble.karacore;

import net.hyble.karacore.branding.HybleBranding;
import net.hyble.karacore.config.KaraCoreConfig;
import net.hyble.karacore.mode.ServerMode;

/**
 * KaraCore - High-Performance Minecraft Server
 * Powered by Hyble
 *
 * @author Hyble
 * @version 1.21.11-1.0.0
 */
public final class KaraCore {

    public static final String NAME = "KaraCore";
    public static final String VERSION = "1.21.11-1.0.0";
    public static final String DEVELOPER = "Hyble";
    public static final String WEBSITE = "https://hyble.net";
    public static final String GITHUB = "https://github.com/hybleltd/karacore";
    public static final String DISCORD = "https://discord.gg/hyble";

    private static KaraCore instance;
    private static boolean initialized = false;

    private ServerMode serverMode;
    private KaraCoreConfig config;

    private KaraCore() {
        // Private constructor
    }

    public static KaraCore getInstance() {
        if (instance == null) {
            instance = new KaraCore();
        }
        return instance;
    }

    public static void initialize() {
        if (initialized) {
            return;
        }

        KaraCore core = getInstance();

        // Print startup banner
        HybleBranding.printBanner();

        // Load configuration
        core.config = new KaraCoreConfig();
        core.config.load();

        // Set server mode
        core.serverMode = core.config.getServerMode();

        // Print optimization status
        HybleBranding.printOptimizations();

        // Print mode info
        HybleBranding.printModeInfo(core.serverMode);

        // Print support info
        HybleBranding.printSupportInfo();

        initialized = true;
    }

    public static boolean isInitialized() {
        return initialized;
    }

    public ServerMode getServerMode() {
        return serverMode;
    }

    public void setServerMode(ServerMode mode) {
        this.serverMode = mode;
    }

    public KaraCoreConfig getConfig() {
        return config;
    }

    public static String getVersionString() {
        return NAME + " " + VERSION;
    }

    public static String getBrandString() {
        return NAME + " by " + DEVELOPER;
    }
}
