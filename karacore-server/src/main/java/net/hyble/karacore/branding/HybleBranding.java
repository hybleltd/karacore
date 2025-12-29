package net.hyble.karacore.branding;

import net.hyble.karacore.KaraCore;
import net.hyble.karacore.mode.ServerMode;

import java.util.logging.Logger;

/**
 * Hyble Branding System for KaraCore
 * Handles all branding, banners, and credit displays.
 *
 * @author Hyble
 */
public final class HybleBranding {

    private static final Logger LOGGER = Logger.getLogger("KaraCore");

    private static final String[] BANNER = {
        "",
        "  \u2588\u2588\u2557  \u2588\u2588\u2557 \u2588\u2588\u2588\u2588\u2588\u2557 \u2588\u2588\u2588\u2588\u2588\u2588\u2557  \u2588\u2588\u2588\u2588\u2588\u2557  \u2588\u2588\u2588\u2588\u2588\u2588\u2557 \u2588\u2588\u2588\u2588\u2588\u2588\u2557 \u2588\u2588\u2588\u2588\u2588\u2588\u2557 \u2588\u2588\u2588\u2588\u2588\u2588\u2588\u2557",
        "  \u2588\u2588\u2551 \u2588\u2588\u2554\u255d\u2588\u2588\u2554\u2550\u2550\u2588\u2588\u2557\u2588\u2588\u2554\u2550\u2550\u2588\u2588\u2557\u2588\u2588\u2554\u2550\u2550\u2588\u2588\u2557\u2588\u2588\u2554\u2550\u2550\u2550\u2550\u255d\u2588\u2588\u2554\u2550\u2550\u2550\u2588\u2588\u2557\u2588\u2588\u2554\u2550\u2550\u2588\u2588\u2557\u2588\u2588\u2554\u2550\u2550\u2550\u2550\u255d",
        "  \u2588\u2588\u2588\u2588\u2588\u2554\u255d \u2588\u2588\u2588\u2588\u2588\u2588\u2588\u2551\u2588\u2588\u2588\u2588\u2588\u2588\u2554\u255d\u2588\u2588\u2588\u2588\u2588\u2588\u2588\u2551\u2588\u2588\u2551     \u2588\u2588\u2551   \u2588\u2588\u2551\u2588\u2588\u2588\u2588\u2588\u2588\u2554\u255d\u2588\u2588\u2588\u2588\u2588\u2557  ",
        "  \u2588\u2588\u2554\u2550\u2588\u2588\u2557 \u2588\u2588\u2554\u2550\u2550\u2588\u2588\u2551\u2588\u2588\u2554\u2550\u2550\u2588\u2588\u2557\u2588\u2588\u2554\u2550\u2550\u2588\u2588\u2551\u2588\u2588\u2551     \u2588\u2588\u2551   \u2588\u2588\u2551\u2588\u2588\u2554\u2550\u2550\u2588\u2588\u2557\u2588\u2588\u2554\u2550\u2550\u255d  ",
        "  \u2588\u2588\u2551  \u2588\u2588\u2557\u2588\u2588\u2551  \u2588\u2588\u2551\u2588\u2588\u2551  \u2588\u2588\u2551\u2588\u2588\u2551  \u2588\u2588\u2551\u255a\u2588\u2588\u2588\u2588\u2588\u2588\u2557\u255a\u2588\u2588\u2588\u2588\u2588\u2588\u2554\u255d\u2588\u2588\u2551  \u2588\u2588\u2551\u2588\u2588\u2588\u2588\u2588\u2588\u2588\u2557",
        "  \u255a\u2550\u255d  \u255a\u2550\u255d\u255a\u2550\u255d  \u255a\u2550\u255d\u255a\u2550\u255d  \u255a\u2550\u255d\u255a\u2550\u255d  \u255a\u2550\u255d \u255a\u2550\u2550\u2550\u2550\u2550\u255d \u255a\u2550\u2550\u2550\u2550\u2550\u255d \u255a\u2550\u255d  \u255a\u2550\u255d\u255a\u2550\u2550\u2550\u2550\u2550\u2550\u255d",
        "",
        "         High-Performance Multi-Threaded Minecraft Server",
        ""
    };

    private HybleBranding() {
        // Static class
    }

    /**
     * Print the startup banner to console
     */
    public static void printBanner() {
        LOGGER.info("");
        LOGGER.info("================================================================================");

        for (String line : BANNER) {
            LOGGER.info(line);
        }

        LOGGER.info("  Version: " + KaraCore.VERSION);
        LOGGER.info("  Powered by " + KaraCore.DEVELOPER);
        LOGGER.info("  " + KaraCore.GITHUB);
        LOGGER.info("");
        LOGGER.info("================================================================================");
        LOGGER.info("");
    }

    /**
     * Print active optimizations
     */
    public static void printOptimizations() {
        LOGGER.info("Optimizations Active:");
        LOGGER.info("  [+] Multi-Threading (Folia Regions)");
        LOGGER.info("  [+] SIMD Optimizations (8x Map Rendering)");
        LOGGER.info("  [+] Async Mob Spawning (+15% Performance)");
        LOGGER.info("  [+] Native Chunk Serialization (+50% I/O)");
        LOGGER.info("  [+] DAB System (Distance-based AI)");
        LOGGER.info("");
    }

    /**
     * Print server mode information
     */
    public static void printModeInfo(ServerMode mode) {
        LOGGER.info("Server Mode: " + mode.getDisplayName());

        switch (mode) {
            case SKYBLOCK -> {
                LOGGER.info("  - Island Isolation: Enabled");
                LOGGER.info("  - Region Threads: 16");
                LOGGER.info("  - Bedrock Support: Enabled");
            }
            case HUB -> {
                LOGGER.info("  - Lobby Optimization: Enabled");
                LOGGER.info("  - Region Threads: 4");
                LOGGER.info("  - Packet Reduction: Active");
            }
        }
        LOGGER.info("");
    }

    /**
     * Print support information
     */
    public static void printSupportInfo() {
        LOGGER.info("Support:");
        LOGGER.info("  Discord: " + KaraCore.DISCORD);
        LOGGER.info("  Website: " + KaraCore.WEBSITE);
        LOGGER.info("");
        LOGGER.info("================================================================================");
        LOGGER.info("");
    }

    /**
     * Get credits message for in-game display
     */
    public static String getCreditsMessage() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n");
        sb.append("§6§l============= KaraCore Credits =============§r\n");
        sb.append("\n");
        sb.append("§e  Developer: §f").append(KaraCore.DEVELOPER).append("\n");
        sb.append("§e  Version: §f").append(KaraCore.VERSION).append("\n");
        sb.append("\n");
        sb.append("§7  High-Performance Minecraft Server\n");
        sb.append("§7  Multi-Threaded & Optimized\n");
        sb.append("\n");
        sb.append("§b  Website: §f").append(KaraCore.WEBSITE).append("\n");
        sb.append("§b  Discord: §f").append(KaraCore.DISCORD).append("\n");
        sb.append("§b  GitHub: §f").append(KaraCore.GITHUB).append("\n");
        sb.append("\n");
        sb.append("§6§l=============================================§r\n");
        return sb.toString();
    }

    /**
     * Get short version string for MOTD/display
     */
    public static String getShortBrand() {
        return "§6KaraCore §8| §ePowered by Hyble";
    }

    /**
     * Get version info for /version command
     */
    public static String getVersionInfo() {
        return "§6KaraCore §7" + KaraCore.VERSION + " §8- §ePowered by Hyble";
    }
}
