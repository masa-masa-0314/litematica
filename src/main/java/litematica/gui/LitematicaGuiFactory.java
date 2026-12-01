package litematica.gui;

import malilib.gui.config.forge.BaseModGuiFactory;

public class LitematicaGuiFactory extends BaseModGuiFactory
{
    public LitematicaGuiFactory()
    {
        super(ConfigScreen::create);
    }
}
