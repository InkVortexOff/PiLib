package pi6.f1xal.lib;

import org.bukkit.entity.Player;

 
                               
 
public final class Perms {

    private Perms() {
    }

    public static boolean has(Player player, String permission) {
        return player != null && (player.isOp() || player.hasPermission(permission));
    }

                                                  
    public static boolean hasAny(Player player, String... permissions) {
        if (player == null) return false;
        if (player.isOp()) return true;
        for (String p : permissions) {
            if (player.hasPermission(p)) return true;
        }
        return false;
    }
}