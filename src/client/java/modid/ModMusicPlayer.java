package modid;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.AbstractSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;

public class ModMusicPlayer {

    private static LoopingMusicInstance currentMusic = null;
//stop tracksksksk
    public static void play(SoundEvent sound) {
        stop();

        currentMusic = new LoopingMusicInstance(sound);
        Minecraft.getInstance().getSoundManager().play(currentMusic);
    }
    public static void stop() {
        if (currentMusic != null) {
            Minecraft.getInstance().getSoundManager().stop(currentMusic);
            currentMusic = null;
        }
    }
    public static void tick() {
        if (currentMusic != null) {
            currentMusic.updatePosition();
        }
    }
    private static class LoopingMusicInstance extends AbstractSoundInstance {

        protected LoopingMusicInstance(SoundEvent sound) {
            super(sound.getLocation(), SoundSource.MUSIC, RandomSource.create());
            this.looping = true;
            this.delay = 0;
            this.volume = 1.0f;
            this.pitch = 1.0f;
            updatePosition();
        }

        public void updatePosition() {
            if (Minecraft.getInstance().player != null) {
                Vec3 pos = Minecraft.getInstance().player.position();
                this.x = pos.x;
                this.y = pos.y;
                this.z = pos.z;
            }
        }

        @Override
        public SoundInstance.Attenuation getAttenuation() {
            return SoundInstance.Attenuation.NONE; // no fading out when leaving area where you executed the command dum dum
        }
    }
}