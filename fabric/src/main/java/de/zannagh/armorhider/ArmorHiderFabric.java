package de.zannagh.armorhider;

import net.fabricmc.api.ModInitializer;
//? if armor_policy_networking {
/*import de.zannagh.armorhider.net.ForcedArmorPolicyPayload;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerConfigurationConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerConfigurationNetworking;
*///?}

public class ArmorHiderFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        ArmorHider.init();
        //? if armor_policy_networking {
        /*PayloadTypeRegistry.clientboundConfiguration().register(ForcedArmorPolicyPayload.TYPE, ForcedArmorPolicyPayload.CODEC);
        ServerConfigurationConnectionEvents.CONFIGURE.register((listener, server) -> {
            var runtime = ArmorHider.getRuntime();
            if (runtime != null
                    && runtime.getStore().getConfig().serverWideSettings.forceHideArmor
                    && ServerConfigurationNetworking.canSend(listener, ForcedArmorPolicyPayload.TYPE)) {
                ServerConfigurationNetworking.send(listener, ForcedArmorPolicyPayload.INSTANCE);
            }
        });
        *///?}
    }
}
