package dev.corgitaco.corgiscolossalstructures.neoforge.datagen;

import dev.corgitaco.corgiscolossalstructures.CorgisColossalStructures;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = CorgisColossalStructures.MOD_ID)
class NeoForgeDatagen {

    @SubscribeEvent
    private static void onGatherData(GatherDataEvent event) {

    }

}
