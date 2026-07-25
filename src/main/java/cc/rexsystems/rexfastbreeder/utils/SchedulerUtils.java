package cc.rexsystems.rexfastbreeder.utils;

import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.Plugin;

/**
 * Folia-safe scheduling. Uses the entity scheduler when available (Paper/Folia),
 * otherwise falls back to the classic Bukkit scheduler.
 */
public final class SchedulerUtils {

    private static final boolean ENTITY_SCHEDULER = detectEntityScheduler();

    private SchedulerUtils() {
    }

    private static boolean detectEntityScheduler() {
        try {
            Entity.class.getMethod("getScheduler");
            return true;
        } catch (NoSuchMethodException e) {
            return false;
        }
    }

    /**
     * Run a task on the next tick for a specific entity (region-safe on Folia).
     */
    public static void runForEntity(Plugin plugin, Entity entity, Runnable task) {
        if (plugin == null || entity == null || task == null) {
            return;
        }

        if (ENTITY_SCHEDULER) {
            entity.getScheduler().run(plugin, scheduledTask -> task.run(), null);
            return;
        }

        Bukkit.getScheduler().runTask(plugin, task);
    }
}
