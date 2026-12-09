package dev.creeperkatze.illuminate.mixin;

import dev.creeperkatze.illuminate.preview.LightingPreview;
//? if <26.4 {
/*import net.minecraft.client.DeltaTracker;
*///?}
import net.minecraft.client.gui.GuiGraphicsExtractor;
//? if >=26.2 {
import net.minecraft.client.gui.Hud;
//?} else {
/*import net.minecraft.client.gui.Gui;
*///?}
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

//? if >=26.2 {
@Mixin(Hud.class)
//?} else {
/*@Mixin(Gui.class)
*///?}
public class HudMixin {
	// The tab list is the last layer that only draws while the HUD is shown, so F1 hides the preview with it
	//? if >=26.4 {
	@Inject(method = "extractRenderState", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/PlayerTabOverlay;extractRenderState(Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V", shift = At.Shift.AFTER))
	private void illuminate$extractPreview(GuiGraphicsExtractor graphics, CallbackInfo ci) {
	//?} else if >=26.1 {
	/*@Inject(method = "extractTabList", at = @At("TAIL"))
	private void illuminate$extractPreview(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo ci) {
	*///?} else {
	/*@Inject(method = "renderTabList", at = @At("TAIL"))
	private void illuminate$extractPreview(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo ci) {
	*///?}
		LightingPreview.extract(graphics);
	}
}
