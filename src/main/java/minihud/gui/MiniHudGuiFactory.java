package minihud.gui;

import malilib.gui.config.forge.BaseModGuiFactory;

public class MiniHudGuiFactory extends BaseModGuiFactory
{
    public MiniHudGuiFactory()
    {
        super(ConfigScreen::create);
    }
}
