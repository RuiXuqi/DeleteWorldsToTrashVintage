package fuzs.deleteworldstotrash;

import fuzs.deleteworldstotrash.client.handler.WorldTrashHandler;
import net.minecraftforge.common.config.Config;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Config(modid = Tags.MOD_ID)
@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public class DeleteWorldsToTrashConfig {
    private static final String PREFIX = Tags.MOD_ID + ".config.";

    @Config.LangKey(PREFIX + "enable_desktop_recycler")
    public static boolean enableDesktopRecycler = true;

    @Config.LangKey(PREFIX + "enable_file_utils_recycler")
    public static boolean enableFileUtilsRecycler = true;

    @SubscribeEvent
    public static void onConfigChanged(ConfigChangedEvent.OnConfigChangedEvent event) {
        if (event.getModID().equals(Tags.MOD_ID)) {
            ConfigManager.sync(Tags.MOD_ID, Config.Type.INSTANCE);
            WorldTrashHandler.updateSystemRecyclers();
        }
    }
}
