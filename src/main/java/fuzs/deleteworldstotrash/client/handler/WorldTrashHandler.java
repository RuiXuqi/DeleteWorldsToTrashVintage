package fuzs.deleteworldstotrash.client.handler;

import fuzs.deleteworldstotrash.DeleteWorldsToTrash;
import fuzs.deleteworldstotrash.client.recycler.FileUtilsRecycler;
import fuzs.deleteworldstotrash.client.recycler.WorldRecycler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.toasts.SystemToast;
import net.minecraft.util.text.TextComponentTranslation;

import java.io.File;

public class WorldTrashHandler {
    private static final int MAX_DELETE_WORLD_ATTEMPTS = 5;
    private static final WorldRecycler recycler = FileUtilsRecycler.INSTANCE;
    public static String failedName;

    public static boolean tryMoveToTrash(File levelFile, String levelId) {
        if (recycler.isSupported()) {
            for (int i = 0; i < MAX_DELETE_WORLD_ATTEMPTS; ++i) {
                DeleteWorldsToTrash.LOGGER.info("Attempt {} moving {} to trash using {}",
                        i + 1,
                        levelFile.getName(),
                        recycler.getName());
                try {
                    if (recycler.moveToTrash(levelFile)) {
                        return true;
                    }
                } catch (Throwable throwable) {
                    DeleteWorldsToTrash.LOGGER.warn("Failed to delete {}", levelFile, throwable);
                }
            }
        }
        failedName = levelFile.getName();
        TextComponentTranslation title = new TextComponentTranslation("deleteworldstotrash.toast.failed_to_delete_world.title", levelId);
        TextComponentTranslation content = new TextComponentTranslation("deleteworldstotrash.toast.failed_to_delete_world.content");
        SystemToast.addOrUpdate(Minecraft.getMinecraft().getToastGui(), SystemToast.Type.NARRATOR_TOGGLE, title, content);
        return false;
    }

    public static boolean isTrashSupported() {
        return recycler.isSupported();
    }
}
