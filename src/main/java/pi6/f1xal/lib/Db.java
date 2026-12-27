package pi6.f1xal.lib;

import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

 
                                
  
                                                                 
                                                                    
 
public final class Db {

    private final JavaPlugin plugin;
    private final File file;
    private Connection connection;

    public Db(JavaPlugin plugin, String dbFileName) {
        this.plugin = plugin;
        this.file = new File(plugin.getDataFolder(), dbFileName);
    }

    public synchronized Connection conn() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            return connection;
        }
        if (!plugin.getDataFolder().exists() && !plugin.getDataFolder().mkdirs()) {
            plugin.getLogger().warning("Не удалось создать папку плагина");
        }
        connection = DriverManager.getConnection("jdbc:sqlite:" + file.getAbsolutePath());
        try (Statement st = connection.createStatement()) {
            st.execute("PRAGMA journal_mode=WAL");
            st.execute("PRAGMA busy_timeout=3000");
            st.execute("PRAGMA synchronous=NORMAL");
        }
        return connection;
    }

    public synchronized void close() {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException ignored) {
            }
            connection = null;
        }
    }

    public File file() {
        return file;
    }
}