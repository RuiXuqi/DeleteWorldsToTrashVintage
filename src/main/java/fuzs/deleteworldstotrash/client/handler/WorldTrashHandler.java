package fuzs.deleteworldstotrash.client.handler;

import fuzs.deleteworldstotrash.DeleteWorldsToTrash;
import fuzs.deleteworldstotrash.DeleteWorldsToTrashConfig;
import fuzs.deleteworldstotrash.client.recycler.DesktopRecycler;
import fuzs.deleteworldstotrash.client.recycler.FileUtilsRecycler;
import fuzs.deleteworldstotrash.client.recycler.WorldRecycler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.toasts.SystemToast;
import net.minecraft.util.text.TextComponentTranslation;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class WorldTrashHandler {
    private static final int MAX_DELETE_WORLD_ATTEMPTS = 5;
    private static final List<WorldRecycler> SYSTEM_RECYCLERS = new ArrayList<>();
    public static String failedName;

    public static boolean tryMoveToTrash(File levelFile, String levelId) {
        for (WorldRecycler recycler : SYSTEM_RECYCLERS) {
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
        }
        failedName = levelFile.getName();
        TextComponentTranslation title = new TextComponentTranslation("deleteworldstotrash.toast.failed_to_delete_world.title", levelId);
        TextComponentTranslation content = new TextComponentTranslation("deleteworldstotrash.toast.failed_to_delete_world.content");
        SystemToast.addOrUpdate(Minecraft.getMinecraft().getToastGui(), SystemToast.Type.NARRATOR_TOGGLE, title, content);
        return false;
    }

    public static void updateSystemRecyclers() {
        SYSTEM_RECYCLERS.clear();
        if (DeleteWorldsToTrashConfig.enableDesktopRecycler && DesktopRecycler.INSTANCE.isSupported()) {
            SYSTEM_RECYCLERS.add(DesktopRecycler.INSTANCE);
        }
        if (DeleteWorldsToTrashConfig.enableFileUtilsRecycler && FileUtilsRecycler.INSTANCE.isSupported()) {
            SYSTEM_RECYCLERS.add(FileUtilsRecycler.INSTANCE);
        }
    }

    public static boolean isTrashSupported() {
        return !SYSTEM_RECYCLERS.isEmpty();
    }
}
