package cc.rexsystems.rexfastbreeder.listeners;

import cc.rexsystems.rexfastbreeder.RexFastBreeder;
import cc.rexsystems.rexfastbreeder.config.ConfigManager;
import cc.rexsystems.rexfastbreeder.utils.SchedulerUtils;
import org.bukkit.entity.Animals;
import org.bukkit.entity.Breedable;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Villager;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityBreedEvent;

/**
 * Vanilla sets parent age to ~6000 ticks (~5 min) after breeding.
 * This listener overrides that with the configured cooldown.
 */
public final class BreedListener implements Listener {

    private final RexFastBreeder plugin;

    public BreedListener(RexFastBreeder plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onBreed(EntityBreedEvent event) {
        ConfigManager config = plugin.getConfigManager();
        if (!config.isEnabled()) {
            return;
        }

        if (!config.isWorldAllowed(event.getEntity().getWorld())) {
            return;
        }

        LivingEntity mother = event.getMother();
        LivingEntity father = event.getFather();

        if (!isAllowed(mother, config) && !isAllowed(father, config)) {
            return;
        }

        Entity breeder = event.getBreeder();
        if (config.isPlayerCausedOnly() && !(breeder instanceof Player)) {
            return;
        }

        if (config.isRequirePermission()) {
            if (!(breeder instanceof Player player)
                    || !player.hasPermission(config.getFastBreedPermission())) {
                return;
            }
        }

        int cooldownTicks = config.getCooldownTicks();

        if (isAllowed(mother, config)) {
            applyCooldown(mother, cooldownTicks);
        }
        if (isAllowed(father, config)) {
            applyCooldown(father, cooldownTicks);
        }
    }

    private boolean isAllowed(LivingEntity entity, ConfigManager config) {
        if (entity instanceof Villager) {
            return config.isVillagersEnabled();
        }
        return entity instanceof Animals && config.isAnimalAllowed(entity.getType());
    }

    private void applyCooldown(LivingEntity entity, int cooldownTicks) {
        if (!(entity instanceof Breedable breedable)) {
            return;
        }

        SchedulerUtils.runForEntity(plugin, breedable, () -> {
            if (!breedable.isValid() || breedable.isDead() || !breedable.isAdult()) {
                return;
            }
            breedable.setAge(cooldownTicks);
            breedable.setBreed(cooldownTicks <= 0);
        });
    }
}
