package cc.rexsystems.rexfastbreeder.commands;

import cc.rexsystems.rexfastbreeder.RexFastBreeder;
import cc.rexsystems.rexfastbreeder.config.ConfigManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public final class RexFastBreederCommand implements CommandExecutor, TabCompleter {

    private final RexFastBreeder plugin;
    private final ConfigManager configManager;

    public RexFastBreederCommand(RexFastBreeder plugin) {
        this.plugin = plugin;
        this.configManager = plugin.getConfigManager();
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) {
            sendHelp(sender, label);
            return true;
        }

        switch (args[0].toLowerCase()) {
            case "reload" -> handleReload(sender);
            case "help" -> sendHelp(sender, label);
            case "info" -> sendInfo(sender);
            default -> sender.sendMessage(configManager.getMessage("command-not-found"));
        }

        return true;
    }

    private void handleReload(CommandSender sender) {
        if (!sender.hasPermission("rexfastbreeder.reload")) {
            sender.sendMessage(configManager.getMessage("no-permission"));
            return;
        }

        plugin.reload();
        sender.sendMessage(configManager.getMessage("reload-success"));
    }

    private void sendHelp(CommandSender sender, String label) {
        if (!sender.hasPermission("rexfastbreeder.help")) {
            sender.sendMessage(configManager.getMessage("no-permission"));
            return;
        }

        sender.sendMessage("");
        sender.sendMessage("§7§m                    §r §6§lRexFastBreeder §7§m                    ");
        sender.sendMessage("");
        sender.sendMessage("  §e/" + label + " reload §7- Reload the configuration");
        sender.sendMessage("  §e/" + label + " info §7- Show plugin information");
        sender.sendMessage("  §e/" + label + " help §7- Show this help message");
        sender.sendMessage("");
        sender.sendMessage("§7§m                                                          ");
    }

    private void sendInfo(CommandSender sender) {
        if (!sender.hasPermission("rexfastbreeder.info")) {
            sender.sendMessage(configManager.getMessage("no-permission"));
            return;
        }

        sender.sendMessage("");
        sender.sendMessage("§7§m                    §r §6§lRexFastBreeder §7§m                    ");
        sender.sendMessage("");
        sender.sendMessage("  §7Version: §f" + plugin.getDescription().getVersion());
        sender.sendMessage("  §7Author: §fRexSystems");
        sender.sendMessage("  §7Website: §fhttps://rexsystems.me");
        sender.sendMessage("");
        sender.sendMessage("  §7Enabled: §f" + configManager.isEnabled());
        sender.sendMessage("  §7Breed cooldown: §e" + configManager.getCooldownSeconds() + "s"
                + (configManager.getCooldownSeconds() == 0 ? " §7(instant)" : ""));
        sender.sendMessage("");
        sender.sendMessage("§7§m                                                          ");
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 1) {
            return List.of("reload", "info", "help").stream()
                    .filter(s -> s.startsWith(args[0].toLowerCase()))
                    .collect(Collectors.toCollection(ArrayList::new));
        }
        return List.of();
    }
}
