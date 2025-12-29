package net.hyble.karacore.api;

/**
 * KaraCore Public API
 * Use this interface to interact with KaraCore from plugins.
 *
 * @author Hyble
 * @version 1.0.0
 */
public interface KaraCoreAPI {

    /**
     * Get the current KaraCore version
     *
     * @return Version string
     */
    String getVersion();

    /**
     * Get the current server mode (SKYBLOCK, HUB, etc.)
     *
     * @return Server mode name
     */
    String getServerMode();

    /**
     * Check if a specific optimization is enabled
     *
     * @param optimization Optimization name (simd, dab, async-spawning, native-chunks)
     * @return true if enabled
     */
    boolean isOptimizationEnabled(String optimization);

    /**
     * Get the number of active region threads
     *
     * @return Number of region threads
     */
    int getRegionThreadCount();

    /**
     * Check if the server is running in Skyblock mode
     *
     * @return true if Skyblock mode
     */
    boolean isSkyblockMode();

    /**
     * Check if the server is running in Hub mode
     *
     * @return true if Hub mode
     */
    boolean isHubMode();

    /**
     * Get KaraCore developer name
     *
     * @return "Hyble"
     */
    default String getDeveloper() {
        return "Hyble";
    }

    /**
     * Get KaraCore website
     *
     * @return Website URL
     */
    default String getWebsite() {
        return "https://hyble.net";
    }
}
