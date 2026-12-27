package pi6.f1xal.lib;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;

import java.util.Arrays;
import java.util.List;

 
                     
 
public final class Items {

    private Items() {
    }

    public static ItemStack named(Material material, String name) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.displayName(Text.parse(name));
            item.setItemMeta(meta);
        }
        return item;
    }

    public static ItemStack namedLore(Material material, String name, String... lore) {
        ItemStack item = named(material, name);
        ItemMeta meta = item.getItemMeta();
        if (meta != null && lore.length > 0) {
            List<net.kyori.adventure.text.Component> comps = Arrays.stream(lore)
                    .map(Text::parse)
                    .toList();
            meta.lore(comps);
            item.setItemMeta(meta);
        }
        return item;
    }

                                                            
    public static ItemStack head(Player owner, String ownerName) {
        ItemStack item = new ItemStack(Material.PLAYER_HEAD);
        SkullMeta meta = (SkullMeta) item.getItemMeta();
        if (meta != null) {
            meta.setOwningPlayer(owner);
            item.setItemMeta(meta);
        }
        return item;
    }

    public static boolean isAir(ItemStack item) {
        return item == null || item.getType() == Material.AIR;
    }
}