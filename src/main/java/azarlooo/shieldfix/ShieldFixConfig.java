package azarlooo.shieldfix;

import net.uku3lig.ukulib.config.ConfigManager;

import java.io.Serializable;

/** Saved to config/azarlooos_shieldfix.toml */
public class ShieldFixConfig implements Serializable {
    public static final ConfigManager<ShieldFixConfig> MANAGER =
            ConfigManager.createDefault(ShieldFixConfig.class, "azarlooos_shieldfix");

    public int barSize = 100; // percent
}
