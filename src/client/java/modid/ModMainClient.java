package modid;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

public class ModMainClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {

        ModMusicHandler.init();

        ClientPlayNetworking.registerGlobalReceiver(PlayMusicPayload.TYPE, (payload, context) -> {
            int track = payload.track();
            switch (track) {
                case 1 -> ModMusicPlayer.play(ModSounds.WEMMBU_MUSIC.value());
                case 2 -> ModMusicPlayer.play(ModSounds.WEMMBU_MUSIC_1.value());
                case 3 -> ModMusicPlayer.play(ModSounds.WEMMBU_MUSIC_2.value());
                case 4 -> ModMusicPlayer.play(ModSounds.WEMMBU_MUSIC_3.value());
            }
        });

        ClientPlayNetworking.registerGlobalReceiver(StopMusicPayload.TYPE, (payload, context) -> {
            ModMusicPlayer.stop();
        });
    }
}