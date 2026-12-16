package de.colorado.client.mixin;

import de.colorado.client.Hud;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
public class MouseMixin {
    @Inject(method = "onMouseButton", at = @At("HEAD"))
    private void colorado$count(long window, int button, int action, int mods, CallbackInfo ci) {
        if (action != 1 || MinecraftClient.getInstance().currentScreen != null) return;
        if (button == 0) Hud.LEFT.add(System.currentTimeMillis());
        if (button == 1) Hud.RIGHT.add(System.currentTimeMillis());
    }
}
