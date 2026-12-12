package de.zannagh.armorhider.client;

import net.fabricmc.api.ClientModInitializer;
//? if armor_policy_networking {
/*import de.zannagh.armorhider.net.ForcedArmorPolicyPayload;
import de.zannagh.armorhider.server.ServerConfiguration;
import net.fabricmc.fabric.api.client.networking.v1.ClientConfigurationConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientConfigurationNetworking;
*///?}

public class FabricArmorHiderClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ArmorHiderClient.init();
        //? if armor_policy_networking {
        /*var configManager = ArmorHiderClient.CLIENT_CONFIG_MANAGER;
        ClientConfigurationConnectionEvents.INIT.register((listener, client) -> client.execute(configManager::clearServerConfig));
        ClientConfigurationConnectionEvents.DISCONNECT.register((listener, client) -> client.execute(configManager::clearServerConfig));
        ClientConfigurationNetworking.registerGlobalReceiver(ForcedArmorPolicyPayload.TYPE, (payload, context) -> context.client().execute(() -> {
            var initialConfig = new ServerConfiguration();
            initialConfig.serverWideSettings.forceHideArmor = true;
            configManager.setServerConfig(initialConfig);
        }));
        *///?}
    }
}
