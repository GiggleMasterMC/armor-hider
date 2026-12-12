package de.zannagh.armorhider;

import net.fabricmc.api.ModInitializer;
//? if armor_policy_networking {
/*import de.zannagh.armorhider.net.ForcedArmorPolicyPayload;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerConfigurationConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerConfigurationNetworking;
import net.minecraft.network.chat.Component;
*///?}

public class ArmorHiderFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        ArmorHider.init();
        //? if armor_policy_networking {
        /*PayloadTypeRegistry.clientboundConfiguration().register(ForcedArmorPolicyPayload.TYPE, ForcedArmorPolicyPayload.CODEC);
        ServerConfigurationConnectionEvents.CONFIGURE.register((listener, server) -> {
            var runtime = ArmorHider.getRuntime();
            if (runtime == null || !runtime.getStore().getConfig().serverWideSettings.forceHideArmor) {
                return;
            }
            if (!ServerConfigurationNetworking.canSend(listener, ForcedArmorPolicyPayload.TYPE)) {
                listener.disconnect(Component.literal("This server requires the Armor Hider update in the current client modpack."));
                return;
            }
            ServerConfigurationNetworking.send(listener, ForcedArmorPolicyPayload.INSTANCE);
        });
        *///?}
    }
}
