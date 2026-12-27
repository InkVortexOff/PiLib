package pi6.f1xal.lib;

import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.function.Supplier;

 
                                                        
                                                  
 
public final class Async {

    private Async() {
    }

                                                                         
    public static void runAsync(Plugin plugin, Runnable task, Runnable onMain) {
        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            try {
                task.run();
            } finally {
                if (plugin.isEnabled()) {
                    Bukkit.getScheduler().runTask(plugin, onMain);
                }
            }
        });
    }

                                                         
    public static <T> void supplyAsync(Plugin plugin, Supplier<T> supplier, Consumer<T> onMain) {
        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            T value = supplier.get();
            if (plugin.isEnabled()) {
                Bukkit.getScheduler().runTask(plugin, () -> onMain.accept(value));
            }
        });
    }

                                             
    public static <T> CompletableFuture<T> future(Plugin plugin, Supplier<T> supplier) {
        return CompletableFuture.supplyAsync(supplier)
                .thenApplyAsync(value -> {
                    if (!plugin.isEnabled()) return null;
                    return value;
                }, r -> Bukkit.getScheduler().runTask(plugin, r));
    }
}