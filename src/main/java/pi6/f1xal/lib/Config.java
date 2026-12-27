package pi6.f1xal.lib;

import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;

 
                                                                    
 
public final class Config {

    private Config() {
    }

    public static YamlConfiguration load(File file) {
        if (!file.exists()) {
            return new YamlConfiguration();
        }
        return YamlConfiguration.loadConfiguration(file);
    }

    public static YamlConfiguration loadOrSave(org.bukkit.plugin.Plugin plugin, String fileName) {
        File file = new File(plugin.getDataFolder(), fileName);
        if (!file.exists()) {
            plugin.saveResource(fileName, false);
        }
        return load(file);
    }
}