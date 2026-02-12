package com.example;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public class WemmbuMusicMod implements ModInitializer {
    public static final String MOD_ID = "modid";

    public static final Identifier[] SONG_IDS = new Identifier[9];
    public static final SoundEvent[] SONGS = new SoundEvent[9];

    static {
        for (int i = 1; i <= 8; i++) {
            SONG_IDS[i] = Identifier.fromNamespaceAndPath(MOD_ID, "wemmbu" + i);
        }
    }

    @Override
    public void onInitialize() {
        for (int i = 1; i <= 8; i++) {
            SONGS[i] = Registry.register(BuiltInRegistries.SOUND_EVENT,
                    SONG_IDS[i],
                    SoundEvent.createVariableRangeEvent(SONG_IDS[i]));
        }

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                WemmbuMusicCommand.register(dispatcher)
        );
    }
}