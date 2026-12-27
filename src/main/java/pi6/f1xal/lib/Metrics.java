package pi6.f1xal.lib;

import org.bukkit.plugin.java.JavaPlugin;

 
                                                          
 
public final class Metrics {

    private final JavaPlugin plugin;
    private long events;
    private long commands;
    private long errors;

    public Metrics(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    public synchronized void event() {
        events++;
    }

    public synchronized void command() {
        commands++;
    }

    public synchronized void error() {
        errors++;
    }

    public synchronized long events() {
        return events;
    }

    public synchronized long commands() {
        return commands;
    }

    public synchronized long errors() {
        return errors;
    }

    public synchronized void log() {
        plugin.getLogger().info("Metrics: events=" + events + " commands=" + commands + " errors=" + errors);
    }
}