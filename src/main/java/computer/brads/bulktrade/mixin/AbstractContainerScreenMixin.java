package computer.brads.bulktrade.mixin;

import computer.brads.bulktrade.client.ClientRestockScheduler;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.MerchantScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractContainerScreen.class)
public abstract class AbstractContainerScreenMixin {
    @Inject(method = "onClose", at = @At("HEAD"))
    private void bulktrade$onClose(CallbackInfo ci) {
        if ((Object) this instanceof MerchantScreen) {
            ClientRestockScheduler.screenClosed();
        }
    }
}
