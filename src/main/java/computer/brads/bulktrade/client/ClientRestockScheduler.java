package computer.brads.bulktrade.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.MerchantScreen;
import net.minecraft.network.protocol.game.ServerboundSelectTradePacket;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MerchantMenu;
import net.minecraft.world.item.trading.MerchantOffer;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/** Delays re-selection slightly while keeping all Minecraft state access on the client thread. */
public final class ClientRestockScheduler {
    private static final Object LOCK = new Object();
    private static final ScheduledExecutorService DELAY = Executors.newSingleThreadScheduledExecutor(task -> {
        Thread thread = new Thread(task, "BulkVillagerTrading-delay");
        thread.setDaemon(true);
        return thread;
    });

    private static boolean merchantScreenOpen;
    private static boolean taskPending;
    private static int selectedOffer = -1;
    private static long screenGeneration;

    private ClientRestockScheduler() {}

    public static void screenOpened() {
        synchronized (LOCK) {
            merchantScreenOpen = true;
            taskPending = false;
            selectedOffer = 0;
            screenGeneration++;
        }
    }

    public static void screenClosed() {
        synchronized (LOCK) {
            merchantScreenOpen = false;
            taskPending = false;
            selectedOffer = -1;
            screenGeneration++;
        }
    }

    public static void selectionChanged(int offerIndex) {
        synchronized (LOCK) {
            if (merchantScreenOpen && offerIndex >= 0) {
                selectedOffer = offerIndex;
            }
        }
    }

    public static void tradeCompleted(MerchantMenu menu) {
        final int offerIndex;
        final long generation;
        synchronized (LOCK) {
            if (!merchantScreenOpen || taskPending || selectedOffer < 0) {
                return;
            }
            taskPending = true;
            offerIndex = selectedOffer;
            generation = screenGeneration;
        }

        DELAY.schedule(() -> Minecraft.getInstance().execute(() -> restockIfStillValid(menu, offerIndex, generation)),
                150, TimeUnit.MILLISECONDS);
    }

    private static void restockIfStillValid(MerchantMenu menu, int offerIndex, long generation) {
        synchronized (LOCK) {
            if (!merchantScreenOpen || generation != screenGeneration) {
                return;
            }
            taskPending = false;
            if (selectedOffer != offerIndex) {
                return;
            }
        }

        Minecraft minecraft = Minecraft.getInstance();
        Player player = minecraft.player;
        if (!(minecraft.screen instanceof MerchantScreen)
                || player == null
                || player.containerMenu != menu
                || minecraft.getConnection() == null) {
            return;
        }

        if (offerIndex < 0 || offerIndex >= menu.getOffers().size()) {
            return;
        }

        MerchantOffer offer = menu.getOffers().get(offerIndex);
        if (offer.isOutOfStock()) {
            return;
        }

        menu.setSelectionHint(offerIndex);
        menu.tryMoveItems(offerIndex);
        minecraft.getConnection().send(new ServerboundSelectTradePacket(offerIndex));
    }
}
