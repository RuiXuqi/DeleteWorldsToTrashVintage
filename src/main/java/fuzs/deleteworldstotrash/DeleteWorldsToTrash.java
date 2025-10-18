package fuzs.deleteworldstotrash;

import net.minecraftforge.fml.common.Mod;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(modid = Tags.MOD_ID, name = Tags.MOD_NAME, version = Tags.VERSION, dependencies = "required-after:mixinbooter@[8.0,)", clientSideOnly = true, acceptableRemoteVersions = "*")
public class DeleteWorldsToTrash {
    public static final Logger LOGGER = LogManager.getLogger(Tags.MOD_NAME);
}
