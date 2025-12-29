package net.hyble.karacore.mode;

/**
 * Server operating modes for KaraCore
 * Each mode has optimized settings for specific use cases.
 *
 * @author Hyble
 */
public enum ServerMode {

    /**
     * Skyblock mode - Optimized for island-based gameplay
     * Features: Island isolation, parallel region processing, 16 threads
     */
    SKYBLOCK("Skyblock", "SKYBLOCK", 16, true),

    /**
     * Hub mode - Optimized for lobby/hub servers
     * Features: Clustered players, packet reduction, 4 threads
     */
    HUB("Hub", "HUB", 4, false);

    private final String displayName;
    private final String configName;
    private final int defaultRegionThreads;
    private final boolean isolatedRegions;

    ServerMode(String displayName, String configName, int defaultRegionThreads, boolean isolatedRegions) {
        this.displayName = displayName;
        this.configName = configName;
        this.defaultRegionThreads = defaultRegionThreads;
        this.isolatedRegions = isolatedRegions;
    }

    /**
     * Get display name for logging/UI
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * Get config file name
     */
    public String getConfigName() {
        return configName;
    }

    /**
     * Get default region thread count for this mode
     */
    public int getDefaultRegionThreads() {
        return defaultRegionThreads;
    }

    /**
     * Whether this mode uses isolated regions (one per island/arena)
     */
    public boolean usesIsolatedRegions() {
        return isolatedRegions;
    }

    /**
     * Get config file path
     */
    public String getConfigPath() {
        return "configs/" + configName.toLowerCase() + ".yml";
    }

    /**
     * Parse mode from string
     */
    public static ServerMode fromString(String name) {
        if (name == null || name.isEmpty()) {
            return SKYBLOCK; // Default
        }

        for (ServerMode mode : values()) {
            if (mode.configName.equalsIgnoreCase(name) || mode.displayName.equalsIgnoreCase(name)) {
                return mode;
            }
        }

        return SKYBLOCK; // Default fallback
    }
}
