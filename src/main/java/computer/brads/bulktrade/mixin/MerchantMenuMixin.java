package computer.brads.bulktrade.mixin;

import computer.brads.bulktrade.client.ClientRestockScheduler;
import net.minecraft.world.inventory.MerchantMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MerchantMenu.class)
public abstract class MerchantMenuMixin {
    @Inject(method = "playTradeSound", at = @At("TAIL"))
    private void bulktrade$afterTradeSound(CallbackInfo ci) {
        ClientRestockScheduler.tradeCompleted((MerchantMenu) (Object) this);
    }
}
