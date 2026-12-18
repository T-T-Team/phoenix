package dev.tnt.phoenix.client;

import dev.tnt.phoenix.Phoenix;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(value = Phoenix.MOD_ID, dist = Dist.CLIENT)
public final class PhoenixNeoForgeClient {

    public PhoenixNeoForgeClient(IEventBus modEventBus) {
        PhoenixClient.init();
    }
}
