package dev.corgitaco.corgiscolossalstructures.neoforge;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

/**
 * Main class for the mod on the NeoForge platform.
 */
@Mod(dev.corgitaco.corgiscolossalstructures.CorgisColossalStructures.MOD_ID)
public class CorgisColossalStructures {
    public CorgisColossalStructures(IEventBus eventBus) {
        dev.corgitaco.corgiscolossalstructures.CorgisColossalStructures.init();
    }
}
