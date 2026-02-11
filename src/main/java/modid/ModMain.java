package modid;

import net.fabricmc.api.ModInitializer;

public class ModMain implements ModInitializer {
    @Override
    public void onInitialize() {
        ModSounds.register();
        ModPackets.register();
        ModCommands.register();
    }
}