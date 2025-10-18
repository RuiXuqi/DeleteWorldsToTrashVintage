package fuzs.deleteworldstotrash.mixin.client;

import fuzs.deleteworldstotrash.Tags;
import net.minecraft.client.gui.GuiListWorldSelectionEntry;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.Util;
import net.minecraft.world.storage.WorldSummary;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(GuiListWorldSelectionEntry.class)
public class GuiListWorldSelectionEntryMixin {
    @Unique
    private static final String KEY_DELETE_WARNING_TRASH = Tags.MOD_ID + ".selectWorld.deleteButton.trash";
    @Unique
    private static final String KEY_DELETE_WARNING_RECYCLE_BIN = Tags.MOD_ID + ".selectWorld.deleteButton.recycle_bin";

    @Shadow
    @Final
    private WorldSummary worldSummary;

    @ModifyArg(
            method = "deleteWorld",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/GuiYesNo;<init>(Lnet/minecraft/client/gui/GuiYesNoCallback;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V",
                    ordinal = 0
            ),
            index = 2
    )
    private String modifyArgs(String par2) {
        return I18n.format(deleteworldstotrash$hasRecycleBin() ? KEY_DELETE_WARNING_RECYCLE_BIN : KEY_DELETE_WARNING_TRASH, this.worldSummary.getDisplayName());
    }

    @Unique
    private static boolean deleteworldstotrash$hasRecycleBin() {
        return Util.getOSType() == Util.EnumOS.WINDOWS;
    }
}
