package fuzs.deleteworldstotrash;

import fuzs.deleteworldstotrash.client.handler.WorldTrashHandler;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(modid = Tags.MOD_ID, name = Tags.MOD_NAME, version = Tags.VERSION, dependencies = "required-after:cleanroom", clientSideOnly = true, acceptableRemoteVersions = "*")
public class DeleteWorldsToTrash {
    public static final Logger LOGGER = LogManager.getLogger(Tags.MOD_NAME);

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        WorldTrashHandler.updateSystemRecyclers();
    }
}
