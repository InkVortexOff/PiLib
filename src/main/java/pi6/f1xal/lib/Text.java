package pi6.f1xal.lib;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

 
                                                                  
 
public final class Text {

    private static final Pattern HEX = Pattern.compile("#([0-9a-fA-F]{6})");
    private static final MiniMessage MINI = MiniMessage.miniMessage();

    private Text() {
    }

                                                  
    public static Component parse(String input) {
        if (input == null || input.isEmpty()) {
            return Component.empty();
        }
        String legacy = colorHex(input);
        if (legacy.indexOf('\u00a7') >= 0) {
            return LegacyComponentSerializer.legacySection().deserialize(legacy);
        }
        return MINI.deserialize(legacy);
    }

                                             
    public static String gradient(String from, String to, String text) {
        return "<gradient:" + from + ":" + to + ">" + text + "</gradient>";
    }

    public static String color(String text) {
        if (text == null) return "";
        return ChatColor.translateAlternateColorCodes('&', text);
    }

                                                               
    public static String colorHex(String text) {
        if (text == null) return "";
        Matcher m = HEX.matcher(text);
        StringBuilder sb = new StringBuilder();
        while (m.find()) {
            String hex = m.group(1);
            StringBuilder b = new StringBuilder("§x");
            for (char c : hex.toCharArray()) {
                b.append('§').append(Character.toLowerCase(c));
            }
            m.appendReplacement(sb, Matcher.quoteReplacement(b.toString()));
        }
        m.appendTail(sb);
        return color(sb.toString());
    }

                                               
    public static String prefixed(String prefix, String msg) {
        return color("&6&l[" + prefix + "] &7" + msg);
    }

    public static void send(CommandSender to, String text) {
        to.sendMessage(color(text));
    }
}