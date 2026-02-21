package dev.corgitaco.corgiscolossalstructures.fabric;

import dev.corgitaco.corgiscolossalstructures.CorgisColossalStructures;
import net.fabricmc.api.ModInitializer;

/**
 * This class is the entrypoint for the mod on the Fabric platform.
 */
public class CorgisColossalStructuresFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        CorgisColossalStructures.init();
    }
}
