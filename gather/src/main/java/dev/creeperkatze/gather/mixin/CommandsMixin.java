package dev.creeperkatze.gather.mixin;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.commands.BanIpCommands;
import net.minecraft.server.commands.BanListCommands;
import net.minecraft.server.commands.BanPlayerCommands;
import net.minecraft.server.commands.PardonCommand;
import net.minecraft.server.commands.PardonIpCommand;
import net.minecraft.server.commands.SetPlayerIdleTimeoutCommand;
import net.minecraft.server.commands.WhitelistCommand;
//? if <26.4 {
/*import org.spongepowered.asm.mixin.Final;
*///?}
import org.spongepowered.asm.mixin.Mixin;
//? if <26.4 {
/*import org.spongepowered.asm.mixin.Shadow;
*///?}
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Commands.class)
public class CommandsMixin {
	//? if >=26.4 {
	@Inject(method = "registerVanillaCommands", at = @At("TAIL"))
	private static void gather$registerServerCommands(CommandDispatcher<CommandSourceStack> dispatcher,
			Commands.CommandSelection selection, CommandBuildContext context, CallbackInfo ci) {
		if (selection == Commands.CommandSelection.INTEGRATED) {
			gather$register(dispatcher);
		}
	}
	//?} else {
	/*@Shadow
	@Final
	private CommandDispatcher<CommandSourceStack> dispatcher;

	@Inject(method = "<init>", at = @At("TAIL"))
	private void gather$registerServerCommands(Commands.CommandSelection selection, CommandBuildContext context,
			CallbackInfo ci) {
		if (selection == Commands.CommandSelection.INTEGRATED) {
			gather$register(this.dispatcher);
		}
	}
	*///?}

	@Unique
	private static void gather$register(CommandDispatcher<CommandSourceStack> dispatcher) {
		BanIpCommands.register(dispatcher);
		BanListCommands.register(dispatcher);
		BanPlayerCommands.register(dispatcher);
		PardonCommand.register(dispatcher);
		PardonIpCommand.register(dispatcher);
		SetPlayerIdleTimeoutCommand.register(dispatcher);
		WhitelistCommand.register(dispatcher);
	}
}
