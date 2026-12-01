package litematica;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

import malilib.registry.Registry;
import litematica.config.Configs;

@Mod(
        modid = Reference.MOD_ID,
        name = Reference.MOD_NAME,
        version = Reference.MOD_VERSION,
        dependencies = "required-after:malilib",
        guiFactory = "litematica.gui.LitematicaGuiFactory",
        clientSideOnly = true,
        acceptedMinecraftVersions = "1.12.2"
)
public class Litematica
{
    public static final Logger logger = LogManager.getLogger(Reference.MOD_ID);

    @Mod.EventHandler
    public void onPreInit(FMLPreInitializationEvent event)
    {
        Registry.INITIALIZATION_DISPATCHER.registerInitializationHandler(new InitHandler());
    }

    public static void printDebug(String key, Object... args)
    {
        if (Configs.Generic.DEBUG_MESSAGES.getBooleanValue())
        {
            logger.info(String.format(key, args));
        }
    }
}
