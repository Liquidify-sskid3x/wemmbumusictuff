package modid;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record PlayMusicPayload(int track) implements CustomPacketPayload {

    public static final Type<PlayMusicPayload> TYPE =
            new Type<>(ResourceLocation.parse("modid:play_music"));

    public static final StreamCodec<RegistryFriendlyByteBuf, PlayMusicPayload> CODEC =
            StreamCodec.composite(
                    ByteBufCodecs.INT, PlayMusicPayload::track,
                    PlayMusicPayload::new
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}