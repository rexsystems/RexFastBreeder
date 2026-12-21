package cc.rexsystems.rexfastbreeder.config;

import cc.rexsystems.rexfastbreeder.RexFastBreeder;
import cc.rexsystems.rexfastbreeder.utils.ColorUtils;
import org.bukkit.World;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.EntityType;

import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public final class ConfigManager {

    private final RexFastBreeder plugin;
    private FileConfiguration config;

    private String prefix;
    private boolean enabled;
    private int cooldownSeconds;
    private boolean playerCausedOnly;
    private boolean requirePermission;
    private String fastBreedPermission;

    private FilterMode worldMode;
    private final Set<String> worldList = new HashSet<>();
    private FilterMode animalMode;
    private final Set<EntityType> animalList = new HashSet<>();
    private boolean villagersEnabled;

    public ConfigManager(RexFastBreeder plugin) {
        this.plugin = plugin;
        plugin.saveDefaultConfig();
        reload();
    }

    public void reload() {
        plugin.reloadConfig();
        config = plugin.getConfig();
        loadConfig();
    }

    private void loadConfig() {
        prefix = config.getString("messages.prefix", "&7[&#f75634RexFastBreeder&7] ");

        enabled = config.getBoolean("settings.enabled", true);
        cooldownSeconds = Math.max(0, config.getInt("settings.cooldown-seconds", 0));
        playerCausedOnly = config.getBoolean("settings.player-caused-only", false);
        requirePermission = config.getBoolean("settings.require-permission", false);
        fastBreedPermission = config.getString("settings.permission", "rexfastbreeder.fastbreed");

        worldMode = FilterMode.from(config.getString("worlds.mode", "all"));
        worldList.clear();
        for (String name : config.getStringList("worlds.list")) {
            if (name != null && !name.isBlank()) {
                worldList.add(name.toLowerCase(Locale.ROOT));
            }
        }

        animalMode = FilterMode.from(config.getString("animals.mode", "all"));
        animalList.clear();
        List<String> types = config.getStringList("animals.list");
        for (String raw : types) {
            if (raw == null || raw.isBlank()) {
                continue;
            }
            try {
                animalList.add(EntityType.valueOf(raw.trim().toUpperCase(Locale.ROOT)));
            } catch (IllegalArgumentException ex) {
                plugin.getLogger().warning("Unknown animal type in config: " + raw);
            }
        }

        villagersEnabled = config.getBoolean("villagers.enabled", true);
    }

    public String getPrefix() {
        return prefix;
    }

    public String getMessage(String path) {
        String message = config.getString("messages." + path, "");
        message = message.replace("%prefix%", prefix);
        return ColorUtils.colorize(message);
    }

    public boolean isEnabled() {
        return enabled;
    }

    public int getCooldownSeconds() {
        return cooldownSeconds;
    }

    /** Age ticks to apply after breeding (20 ticks = 1 second). */
    public int getCooldownTicks() {
        return cooldownSeconds * 20;
    }

    public boolean isPlayerCausedOnly() {
        return playerCausedOnly;
    }

    public boolean isRequirePermission() {
        return requirePermission;
    }

    public String getFastBreedPermission() {
        return fastBreedPermission;
    }

    public boolean isWorldAllowed(World world) {
        if (world == null) {
            return false;
        }
        String name = world.getName().toLowerCase(Locale.ROOT);
        return switch (worldMode) {
            case ALL -> true;
            case WHITELIST -> worldList.contains(name);
            case BLACKLIST -> !worldList.contains(name);
        };
    }

    public boolean isAnimalAllowed(EntityType type) {
        if (type == null) {
            return false;
        }
        return switch (animalMode) {
            case ALL -> true;
            case WHITELIST -> animalList.contains(type);
            case BLACKLIST -> !animalList.contains(type);
        };
    }

    public boolean isVillagersEnabled() {
        return villagersEnabled;
    }

    public enum FilterMode {
        ALL, WHITELIST, BLACKLIST;

        static FilterMode from(String value) {
            if (value == null) {
                return ALL;
            }
            return switch (value.trim().toLowerCase(Locale.ROOT)) {
                case "whitelist", "allow", "include" -> WHITELIST;
                case "blacklist", "deny", "exclude" -> BLACKLIST;
                default -> ALL;
            };
        }
    }
}
