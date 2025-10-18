package fuzs.deleteworldstotrash.mixin.client;

import fuzs.deleteworldstotrash.Tags;
import fuzs.deleteworldstotrash.client.handler.WorldTrashHandler;
import net.minecraft.client.gui.GuiListWorldSelectionEntry;
import net.minecraft.client.gui.GuiYesNoCallback;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.Util;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.storage.WorldSummary;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(GuiListWorldSelectionEntry.class)
public class GuiListWorldSelectionEntryMixin {
    @Unique
    private static final String KEY_DELETE_WARNING_TRASH = Tags.MOD_ID + ".selectWorld.deleteButton.trash";
    @Unique
    private static final String KEY_DELETE_WARNING_RECYCLE_BIN = Tags.MOD_ID + ".selectWorld.deleteButton.recycle_bin";

    @Shadow
    @Final
    private WorldSummary worldSummary;

    @ModifyArgs(
            method = "deleteWorld",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/GuiYesNo;<init>(Lnet/minecraft/client/gui/GuiYesNoCallback;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V",
                    ordinal = 0
            )
    )
    private void modifyArgs(Args args) {
        boolean isFailedWorld = this.worldSummary.getFileName().equals(WorldTrashHandler.failedName);
        // If choose cancel, you can try to trash it again.
        GuiYesNoCallback original = args.get(0);
        GuiYesNoCallback callback = (result, id) -> {
            if (!result && isFailedWorld) {
                WorldTrashHandler.failedName = null;
            }
            original.confirmClicked(result, id);
        };
        args.set(0, callback);
        args.set(2, WorldTrashHandler.isTrashSupported() && !isFailedWorld ? I18n.format(deleteworldstotrash$hasRecycleBin() ? KEY_DELETE_WARNING_RECYCLE_BIN : KEY_DELETE_WARNING_TRASH, this.worldSummary.getDisplayName()) : args.get(2));
        // Be careful that your world will be deleted.
        args.set(3, isFailedWorld ? TextFormatting.RED + I18n.format("deleteworldstotrash.selectWorld.deleteButton.delete_directly") : args.get(3));
    }

    @Unique
    private static boolean deleteworldstotrash$hasRecycleBin() {
        return Util.getOSType() == Util.EnumOS.WINDOWS;
    }
}
