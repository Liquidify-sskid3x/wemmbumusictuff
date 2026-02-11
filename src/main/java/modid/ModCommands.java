package modid;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.level.ServerPlayer;

public class ModCommands {

    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            registerCommand(dispatcher);
        });
    }

    private static void registerCommand(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
                Commands.literal("wemmbumusic")
                        .then(Commands.literal("stop")
                                .executes(ctx -> {
                                    ServerPlayer player = ctx.getSource().getPlayer();
                                    if (player != null) {
                                        ServerPlayNetworking.send(player, new StopMusicPayload());
                                    }
                                    return 1;
                                })
                        )
                        .then(Commands.argument("track", IntegerArgumentType.integer(1, 4))
                                .executes(ctx -> {
                                    int track = IntegerArgumentType.getInteger(ctx, "track");
                                    ServerPlayer player = ctx.getSource().getPlayer();
                                    if (player != null) {
                                        ServerPlayNetworking.send(player, new PlayMusicPayload(track));
                                    }
                                    return 1;
                                })
                        )
        );
    }
}