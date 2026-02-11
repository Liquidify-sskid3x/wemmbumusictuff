package modid;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class ModMusicHandler {

    public static void init() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            ModMusicPlayer.tick();
        });
    }
}