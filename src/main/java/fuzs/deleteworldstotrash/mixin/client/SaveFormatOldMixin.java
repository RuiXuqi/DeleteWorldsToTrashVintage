package fuzs.deleteworldstotrash.mixin.client;

import fuzs.deleteworldstotrash.client.handler.WorldTrashHandler;
import net.minecraft.world.storage.SaveFormatOld;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.io.File;

@Mixin(SaveFormatOld.class)
public class SaveFormatOldMixin {
    @Shadow
    @Final
    public File savesDirectory;

    @Inject(
            method = "deleteWorldDirectory",
            at = @At("HEAD"),
            cancellable = true
    )
    public void deleteLevel(String saveName, CallbackInfoReturnable<Boolean> callbackInfo) {
        File file1 = new File(this.savesDirectory, saveName);
        if (!file1.exists()) {
            callbackInfo.setReturnValue(true);
        } else if (WorldTrashHandler.isTrashSupported()) {
            callbackInfo.setReturnValue(WorldTrashHandler.tryMoveToTrash(file1.toPath(), saveName));
        }
    }
}
