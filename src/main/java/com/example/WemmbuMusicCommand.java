package com.example;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.Holder;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.network.protocol.game.ClientboundStopSoundPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
public class WemmbuMusicCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("wemmbumusic")
                .then(Commands.literal("battleunderabrokensky").executes(ctx -> play(ctx.getSource(), 1)))
                .then(Commands.literal("chaosconstruct").executes(ctx -> play(ctx.getSource(), 2)))
                .then(Commands.literal("chaosking").executes(ctx -> play(ctx.getSource(), 3)))
                .then(Commands.literal("decisivebattle").executes(ctx -> play(ctx.getSource(), 4)))
                .then(Commands.literal("mechanicalGOD").executes(ctx -> play(ctx.getSource(), 5)))
                .then(Commands.literal("playfulmassacre").executes(ctx -> play(ctx.getSource(), 6)))
                .then(Commands.literal("playfulmassacre2v1000").executes(ctx -> play(ctx.getSource(), 7)))
                .then(Commands.literal("voidsideswordfight").executes(ctx -> play(ctx.getSource(), 8)))
                .then(Commands.literal("stop").executes(ctx -> stop(ctx.getSource())))
        );
    }
    private static int play(CommandSourceStack source, int track) throws CommandSyntaxException {
        if (track < 1 || track > 8) return 0;
        ServerPlayer player = source.getPlayerOrException();
        SoundEvent sound = WemmbuMusicMod.SONGS[track];
        double x = player.getX();
        double y = player.getEyeY();
        double z = player.getZ();
        player.connection.send(new ClientboundSoundPacket(
                Holder.direct(sound),
                SoundSource.MUSIC,
                x, y, z,
                1.0F, 1.0F,
                0L
        ));
        return 1;
    }
    private static int stop(CommandSourceStack source) {
        ServerPlayer player = source.getPlayer();
        if (player == null) return 0;
        player.connection.send(new ClientboundStopSoundPacket(null, SoundSource.MUSIC));
        return 1;
    }
}