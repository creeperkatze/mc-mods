package dev.creeperkatze.gather.mixin;

//? if >=26.4 {
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.creeperkatze.gather.LanHosting;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.permissions.PermissionSet;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
//?}
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;

// From 26.4 the host commands check for a host permission instead of the player
@Mixin(ServerPlayer.class)
public class ServerPlayerMixin {
	//? if >=26.4 {
	@Shadow
	@Final
	private MinecraftServer server;

	@ModifyReturnValue(method = "permissions", at = @At("RETURN"))
	private PermissionSet gather$hostPermission(PermissionSet permissions) {
		return LanHosting.withHost(this.server, ((ServerPlayer) (Object) this).nameAndId(), permissions);
	}
	//?}
}
