package dev.tnt.phoenix.client;

import dev.tnt.phoenix.network.S2C_OpenPayoutScreen;
import dev.tnt.phoenix.network.S2C_OpenPhoenixMachineScreen;
import dev.tnt.phoenix.network.S2C_SyncSlotMachineConfigs;
import dev.tnt.phoenix.network.S2C_SyncSlotMachineInputs;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

public final class PhoenixFabricClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        PhoenixClient.init();

        ClientPlayNetworking.registerGlobalReceiver(S2C_SyncSlotMachineConfigs.TYPE, (payload, _) -> payload.handle());
        ClientPlayNetworking.registerGlobalReceiver(S2C_OpenPhoenixMachineScreen.TYPE, (payload, _) -> payload.handle());
        ClientPlayNetworking.registerGlobalReceiver(S2C_OpenPayoutScreen.TYPE, (payload, _) -> payload.handle());
        ClientPlayNetworking.registerGlobalReceiver(S2C_SyncSlotMachineInputs.TYPE, (payload, _) -> payload.handle());
    }
}
