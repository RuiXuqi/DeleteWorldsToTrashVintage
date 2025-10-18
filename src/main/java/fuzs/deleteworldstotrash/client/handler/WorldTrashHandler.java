package fuzs.deleteworldstotrash.client.handler;

import fuzs.deleteworldstotrash.DeleteWorldsToTrash;
import fuzs.deleteworldstotrash.DeleteWorldsToTrashConfig;
import fuzs.deleteworldstotrash.client.recycler.DesktopRecycler;
import fuzs.deleteworldstotrash.client.recycler.FileUtilsRecycler;
import fuzs.deleteworldstotrash.client.recycler.WorldRecycler;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class WorldTrashHandler {
    private static final int MAX_DELETE_WORLD_ATTEMPTS = 5;
    private static final List<WorldRecycler> SYSTEM_RECYCLERS = new ArrayList<>();

    public static boolean tryMoveToTrash(Path levelPath, String levelId) {
        for (WorldRecycler recycler : SYSTEM_RECYCLERS) {
            if (recycler.isSupported()) {
                for (int i = 0; i < MAX_DELETE_WORLD_ATTEMPTS; ++i) {
                    DeleteWorldsToTrash.LOGGER.info("Attempt {} moving {} to trash using {}",
                            i + 1,
                            levelId,
                            recycler.getName());
                    try {
                        if (recycler.moveToTrash(levelPath.toFile())) {
                            return true;
                        }
                    } catch (Throwable throwable) {
                        DeleteWorldsToTrash.LOGGER.warn("Failed to delete {}", levelPath, throwable);
                    }
                }
            }
        }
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
