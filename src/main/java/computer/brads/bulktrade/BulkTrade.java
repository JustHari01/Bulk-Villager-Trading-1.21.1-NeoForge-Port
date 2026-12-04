package computer.brads.bulktrade;

import com.mojang.logging.LogUtils;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(BulkTrade.MODID)
public final class BulkTrade {
    public static final String MODID = "bulktrade";
    public static final Logger LOGGER = LogUtils.getLogger();

    public BulkTrade() {
        LOGGER.info("Loaded {}", "Bulk Villager Trading (UNOFFICIAL)");
    }
}
