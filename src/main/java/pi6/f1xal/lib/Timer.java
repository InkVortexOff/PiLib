package pi6.f1xal.lib;

import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;

 
                                  
 
public final class Timer {

    private Timer() {
    }

    public static BukkitTask repeat(Plugin plugin, long delayTicks, long periodTicks, Runnable task) {
        return Bukkit.getScheduler().runTaskTimer(plugin, task, delayTicks, periodTicks);
    }

    public static BukkitTask repeatAsync(Plugin plugin, long delayTicks, long periodTicks, Runnable task) {
        return Bukkit.getScheduler().runTaskTimerAsynchronously(plugin, task, delayTicks, periodTicks);
    }

    public static BukkitTask later(Plugin plugin, long delayTicks, Runnable task) {
        return Bukkit.getScheduler().runTaskLater(plugin, task, delayTicks);
    }

    public static void cancel(BukkitTask task) {
        if (task != null) {
            task.cancel();
        }
    }
}