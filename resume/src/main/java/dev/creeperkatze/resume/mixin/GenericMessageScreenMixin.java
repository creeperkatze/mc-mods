package dev.creeperkatze.resume.mixin;

import dev.creeperkatze.resume.LoadingBackground;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.GenericMessageScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GenericMessageScreen.class)
public class GenericMessageScreenMixin {
	@Inject(method = "extractBackground", at = @At("HEAD"), cancellable = true)
	//? if >=26.4 {
	private void resume$extractBackground(GuiGraphicsExtractor graphics, CallbackInfo ci) {
	//?} else {
	/*private void resume$extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a, CallbackInfo ci) {
	*///?}
		if (LoadingBackground.extract((GenericMessageScreen) (Object) this, graphics)) {
			ci.cancel();
		}
	}
}
