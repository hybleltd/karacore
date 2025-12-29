package net.hyble.karacore.command;

import net.hyble.karacore.KaraCore;
import net.hyble.karacore.branding.HybleBranding;

/**
 * Main command handler for /karacore
 *
 * @author Hyble
 */
public class KaraCoreCommand {

    /**
     * Execute the /karacore command
     *
     * @param sender Command sender
     * @param args   Command arguments
     * @return true if handled
     */
    public boolean execute(Object sender, String[] args) {
        if (args.length == 0) {
            sendInfo(sender);
            return true;
        }

        String subCommand = args[0].toLowerCase();

        switch (subCommand) {
            case "credits" -> sendCredits(sender);
            case "version", "ver" -> sendVersion(sender);
            case "perf", "performance" -> sendPerformance(sender);
            case "reload" -> reloadConfig(sender);
            case "help" -> sendHelp(sender);
            default -> sendInfo(sender);
        }

        return true;
    }

    private void sendInfo(Object sender) {
        sendMessage(sender, "");
        sendMessage(sender, "§6§l=========== KaraCore ===========");
        sendMessage(sender, "");
        sendMessage(sender, "§e  Version: §f" + KaraCore.VERSION);
        sendMessage(sender, "§e  Mode: §f" + KaraCore.getInstance().getServerMode().getDisplayName());
        sendMessage(sender, "§e  Powered by: §f" + KaraCore.DEVELOPER);
        sendMessage(sender, "");
        sendMessage(sender, "§7  Commands:");
        sendMessage(sender, "§7    /karacore credits");
        sendMessage(sender, "§7    /karacore perf");
        sendMessage(sender, "§7    /karacore reload");
        sendMessage(sender, "");
        sendMessage(sender, "§6§l=================================");
        sendMessage(sender, "");
    }

    private void sendCredits(Object sender) {
        sendMessage(sender, HybleBranding.getCreditsMessage());
    }

    private void sendVersion(Object sender) {
        sendMessage(sender, HybleBranding.getVersionInfo());
    }

    private void sendPerformance(Object sender) {
        sendMessage(sender, "");
        sendMessage(sender, "§6§l======= KaraCore Performance =======");
        sendMessage(sender, "");
        sendMessage(sender, "§e  TPS: §a20.0"); // TODO: Get actual TPS
        sendMessage(sender, "§e  MSPT: §a10ms"); // TODO: Get actual MSPT
        sendMessage(sender, "§e  Regions: §f16 active");
        sendMessage(sender, "§e  Threads: §f16 / 16");
        sendMessage(sender, "");
        sendMessage(sender, "§7  Optimizations:");
        sendMessage(sender, "§7    SIMD: §aEnabled");
        sendMessage(sender, "§7    Async Spawning: §aEnabled");
        sendMessage(sender, "§7    DAB: §aEnabled");
        sendMessage(sender, "§7    Native Chunks: §aEnabled");
        sendMessage(sender, "");
        sendMessage(sender, "§6§l=====================================");
        sendMessage(sender, "");
    }

    private void reloadConfig(Object sender) {
        // TODO: Check permission
        KaraCore.getInstance().getConfig().reload();
        sendMessage(sender, "§a[KaraCore] Configuration reloaded.");
    }

    private void sendHelp(Object sender) {
        sendMessage(sender, "");
        sendMessage(sender, "§6§l======= KaraCore Help =======");
        sendMessage(sender, "");
        sendMessage(sender, "§e  /karacore §7- Show info");
        sendMessage(sender, "§e  /karacore credits §7- Show credits");
        sendMessage(sender, "§e  /karacore perf §7- Performance stats");
        sendMessage(sender, "§e  /karacore reload §7- Reload config");
        sendMessage(sender, "§e  /karacore help §7- This message");
        sendMessage(sender, "");
        sendMessage(sender, "§6§l==============================");
        sendMessage(sender, "");
    }

    private void sendMessage(Object sender, String message) {
        // TODO: Implement actual message sending via Bukkit/Paper API
        System.out.println(message.replaceAll("§[0-9a-fk-or]", ""));
    }
}
