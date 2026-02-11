package modid;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;

public class ModSounds {

    public static final Holder.Reference<SoundEvent> WEMMBU_MUSIC =
            register("wemmbu_music");
    public static final Holder.Reference<SoundEvent> WEMMBU_MUSIC_1 =
            register("wemmbu_music_1");
    public static final Holder.Reference<SoundEvent> WEMMBU_MUSIC_2 =
            register("wemmbu_music_2");
    public static final Holder.Reference<SoundEvent> WEMMBU_MUSIC_3 =
            register("wemmbu_music_3");

    private static Holder.Reference<SoundEvent> register(String name) {
        ResourceLocation id = ResourceLocation.parse("modid:" + name);
        return Registry.registerForHolder(
                BuiltInRegistries.SOUND_EVENT,
                id,
                SoundEvent.createVariableRangeEvent(id)
        );
    }

    public static void register() {}
}