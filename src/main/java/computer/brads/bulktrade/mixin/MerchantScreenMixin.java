package computer.brads.bulktrade.mixin;

import computer.brads.bulktrade.client.ClientRestockScheduler;
import net.minecraft.client.gui.screens.inventory.MerchantScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MerchantScreen.class)
public abstract class MerchantScreenMixin {
    @Shadow private int shopItem;

    @Inject(method = "postButtonClick", at = @At("TAIL"))
    private void bulktrade$rememberSelectedOffer(CallbackInfo ci) {
        ClientRestockScheduler.selectionChanged(this.shopItem);
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void bulktrade$onInit(CallbackInfo ci) {
        ClientRestockScheduler.screenOpened();
    }
}
