package pi6.f1xal.lib;

import org.bukkit.plugin.java.JavaPlugin;

 
                                
  
                                                                        
                                                                         
                                                               
                                                                             
                                                       
  
                                                                      
                                                            
 
public final class PiLib {

    private PiLib() {
    }

    public static final String VERSION = "1.3.0";

    public static PiLogger logger(JavaPlugin plugin) {
        return new PiLogger(plugin);
    }
}