package cc.rexsystems.rexfastbreeder;

import cc.rexsystems.rexfastbreeder.commands.RexFastBreederCommand;
import cc.rexsystems.rexfastbreeder.config.ConfigManager;
import cc.rexsystems.rexfastbreeder.listeners.BreedListener;
import org.bstats.bukkit.Metrics;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public final class RexFastBreeder extends JavaPlugin {

    private static RexFastBreeder instance;
    private ConfigManager configManager;

    @Override
    public void onEnable() {
        instance = this;
        configManager = new ConfigManager(this);

        Bukkit.getPluginManager().registerEvents(new BreedListener(this), this);

        RexFastBreederCommand command = new RexFastBreederCommand(this);
        getCommand("rexfastbreeder").setExecutor(command);
        getCommand("rexfastbreeder").setTabCompleter(command);

        new Metrics(this, 32886);

        getLogger().info("RexFastBreeder enabled - breed cooldown: "
                + configManager.getCooldownSeconds() + "s");
    }

    @Override
    public void onDisable() {
        getLogger().info("RexFastBreeder has been disabled!");
    }

    public void reload() {
        configManager.reload();
    }

    public static RexFastBreeder getInstance() {
        return instance;
    }

    public ConfigManager getConfigManager() {
        return configManager;
    }
}
