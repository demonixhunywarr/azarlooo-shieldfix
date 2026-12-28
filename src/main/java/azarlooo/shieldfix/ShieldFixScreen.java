package azarlooo.shieldfix;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.uku3lig.ukulib.config.option.IntSliderOption;
import net.uku3lig.ukulib.config.option.WidgetCreator;
import net.uku3lig.ukulib.config.screen.AbstractConfigScreen;

public class ShieldFixScreen extends AbstractConfigScreen<ShieldFixConfig> {
    public ShieldFixScreen(Screen parent) {
        super("azarlooos_shieldfix.config.title", parent, ShieldFixConfig.MANAGER);
    }

    @Override
    protected WidgetCreator[] getWidgets(ShieldFixConfig config) {
        return new WidgetCreator[]{
                new IntSliderOption("azarlooos_shieldfix.config.barSize", config.barSize,
                        value -> config.barSize = value,
                        value -> Component.literal(value + "%"), 50, 300, 10)
        };
    }
}
