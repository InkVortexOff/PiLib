package pi6.f1xal.lib;

import org.bukkit.ChatColor;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.logging.Level;

 
                                                             
                                                 
 
public final class PiLogger {

    private final JavaPlugin plugin;

    public PiLogger(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    public void info(String msg) {
        plugin.getLogger().info(msg);
    }

    public void warn(String msg) {
        plugin.getLogger().warning(msg);
    }

    public void error(String msg) {
        plugin.getLogger().log(Level.SEVERE, msg);
    }

    public void error(String msg, Throwable t) {
        plugin.getLogger().log(Level.SEVERE, msg, t);
    }

                                    
    public static String color(String text) {
        return ChatColor.translateAlternateColorCodes('&', text == null ? "" : text);
    }

                                                            
    public static String chat(String prefix, String msg) {
        return color("&6&l[" + prefix + "] &7" + msg);
    }
}