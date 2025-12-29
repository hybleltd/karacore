package net.hyble.karacore.optimization;

import java.util.logging.Logger;

/**
 * DAB (Dynamic Activation of Brains) System
 * Distance-based AI throttling for improved performance.
 *
 * Entities further from players tick less frequently.
 * Based on Pufferfish optimizations.
 *
 * @author Hyble
 */
public final class DABSystem {

    private static final Logger LOGGER = Logger.getLogger("KaraCore");

    // Configuration
    private static boolean enabled = true;
    private static int startDistance = 12;
    private static int maxTickFrequency = 20;
    private static int activationDistanceMod = 8;

    private DABSystem() {
        // Static class
    }

    /**
     * Initialize DAB system with configuration
     */
    public static void initialize(boolean enabled, int startDist, int maxFreq, int distMod) {
        DABSystem.enabled = enabled;
        DABSystem.startDistance = startDist;
        DABSystem.maxTickFrequency = maxFreq;
        DABSystem.activationDistanceMod = distMod;

        if (enabled) {
            LOGGER.info("[DAB] Distance-based AI throttling enabled");
            LOGGER.info("[DAB] Start distance: " + startDistance + " blocks");
            LOGGER.info("[DAB] Max tick frequency: " + maxTickFrequency + " ticks");
        } else {
            LOGGER.info("[DAB] Distance-based AI throttling disabled");
        }
    }

    /**
     * Check if DAB is enabled
     */
    public static boolean isEnabled() {
        return enabled;
    }

    /**
     * Calculate tick frequency for an entity based on distance to nearest player
     *
     * @param distanceSquared Distance squared to nearest player
     * @return Tick frequency (1 = every tick, 20 = once per second)
     */
    public static int calculateTickFrequency(double distanceSquared) {
        if (!enabled) {
            return 1; // Every tick
        }

        double distance = Math.sqrt(distanceSquared);

        if (distance < startDistance) {
            return 1; // Normal tick rate for close entities
        }

        // Calculate frequency based on distance
        // frequency = (distance^2) / (2^activationDistanceMod)
        int frequency = (int) (distanceSquared / (1 << activationDistanceMod));

        // Clamp to max frequency
        return Math.min(Math.max(frequency, 1), maxTickFrequency);
    }

    /**
     * Check if an entity should tick this game tick
     *
     * @param currentTick     Current game tick
     * @param distanceSquared Distance squared to nearest player
     * @return true if entity should tick
     */
    public static boolean shouldTick(long currentTick, double distanceSquared) {
        if (!enabled) {
            return true;
        }

        int frequency = calculateTickFrequency(distanceSquared);
        return currentTick % frequency == 0;
    }

    /**
     * Get status string for display
     */
    public static String getStatusString() {
        if (!enabled) {
            return "Disabled";
        }
        return "Enabled (start: " + startDistance + "b, max: " + maxTickFrequency + "t)";
    }

    // Getters
    public static int getStartDistance() {
        return startDistance;
    }

    public static int getMaxTickFrequency() {
        return maxTickFrequency;
    }

    public static int getActivationDistanceMod() {
        return activationDistanceMod;
    }
}
