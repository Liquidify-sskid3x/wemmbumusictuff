package modid;

import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;

public class ModPackets {

    public static void register() {
        PayloadTypeRegistry.playS2C().register(PlayMusicPayload.TYPE, PlayMusicPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(StopMusicPayload.TYPE, StopMusicPayload.CODEC);
    }
}