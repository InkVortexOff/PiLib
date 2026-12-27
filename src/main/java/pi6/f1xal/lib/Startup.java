package pi6.f1xal.lib;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

 
                                                                
                                                            
                                                              
                                          
 
public final class Startup {

    private static final MiniMessage MINI = MiniMessage.miniMessage();

    private Startup() {
    }

                                            
    public static final String GRADIENT_FROM = "#2DD4BF";
    public static final String GRADIENT_TO = "#38BDF8";

    private static String banner() {
        return String.join("\n",
                "█████ █ ████",
                "█   █ █ █   ",
                "█████ █ █   ",
                "█     █ █   ",
                "█     █ ████"
        );
    }

                                                     
    public static void print(ConsoleCommandSender console, String pluginName, String version) {
        print(console, pluginName, version, List.of());
    }

     
                                                                                     
                                                    
     
    public static void print(ConsoleCommandSender console, String pluginName, String version,
                             List<String> details) {
        for (String line : banner().split("\n")) {
            console.sendMessage(Text.parse(Text.gradient(GRADIENT_FROM, GRADIENT_TO, line)));
        }

        console.sendMessage(MINI.deserialize(""));
        console.sendMessage(MINI.deserialize(info(pluginName,
                "<green>● Плагин был успешно активирован!</green>")));
        console.sendMessage(MINI.deserialize(info(pluginName,
                "<yellow>● Версия плагина: " + version + "</yellow>")));
        console.sendMessage(MINI.deserialize(info(pluginName,
                "<light_purple>● Разработчик: f1xal (PI6)</light_purple>")));

        for (String detail : details) {
            if (detail != null && !detail.isBlank()) {
                console.sendMessage(MINI.deserialize(info(pluginName, detail)));
            }
        }

        console.sendMessage(MINI.deserialize(info(pluginName,
                "<gradient:#FBBF24:#F472B6>❤ Сделано с любовью для PI6</gradient>")));
    }

     
                                                                           
                                                                             
     
    public static void migrateConfig(JavaPlugin plugin) {
        File file = new File(plugin.getDataFolder(), "config.yml");
        if (!file.exists()) {
            plugin.saveDefaultConfig();
            return;
        }

        YamlConfiguration config = YamlConfiguration.loadConfiguration(file);
        InputStream defaultsStream = plugin.getResource("config.yml");
        if (defaultsStream == null) {
            return;
        }
        YamlConfiguration defaults = YamlConfiguration.loadConfiguration(
                new InputStreamReader(defaultsStream, StandardCharsets.UTF_8));

        boolean changed = false;
        for (String key : defaults.getKeys(true)) {
            if (defaults.isConfigurationSection(key) || config.isSet(key)) {
                continue;
            }
            config.set(key, defaults.get(key));
            changed = true;
        }

        if (!changed) {
            return;
        }

        try {
            config.save(file);
        } catch (Exception exception) {
            plugin.getLogger().warning("Не удалось дополнить config.yml новыми ключами: "
                    + exception.getMessage());
        }
    }

     
                                                                    
                                                                               
      
                                                                         
     
    public static void printManaged(JavaPlugin plugin, String pluginName, String[] paths) {
        migrateConfig(plugin);

        List<String> details = new ArrayList<>();
        for (String path : paths) {
            if (plugin.getConfig().isSet(path)) {
                details.add("<light_purple>● " + path + ": <white>"
                        + plugin.getConfig().getString(path, "-") + "</white></light_purple>");
            }
        }

        plugin.getLogger().info("Запуск плагина...");
        print(Bukkit.getConsoleSender(), pluginName, plugin.getDescription().getVersion(), details);
        plugin.getLogger().info(pluginName + " активны");
    }

                                        
    public static void printDisable(String pluginName) {
        Bukkit.getConsoleSender().sendMessage(MINI.deserialize(info(pluginName,
                "<red>● Плагин успешно деактивирован!</red>")));
    }

                                                                                            
    public static String info(String pluginName, String text) {
        return "<gray>⎰ <gradient:" + GRADIENT_FROM + ":" + GRADIENT_TO
                + "><bold>" + pluginName + "</bold></gradient> <gray>⎱</gray> " + text;
    }
}
