package de.colorado.client;

import de.colorado.client.mixin.SimpleOptionAccessor;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.*;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import org.lwjgl.glfw.GLFW;

public class ColoradoClient implements ClientModInitializer {
    public static KeyBinding zoomKey;
    private static KeyBinding menuKey;
    private boolean sprinting, bright;
    private double oldGamma;

    @Override
    public void onInitializeClient() {
        Config.load();
        menuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding("Colorado Menü", GLFW.GLFW_KEY_RIGHT_SHIFT, "Colorado Client"));
        zoomKey = KeyBindingHelper.registerKeyBinding(new KeyBinding("Zoom", GLFW.GLFW_KEY_C, "Colorado Client"));
        HudRenderCallback.EVENT.register((ctx, tick) -> Hud.render(ctx));
        ClientTickEvents.END_CLIENT_TICK.register(this::tick);
        ClientLifecycleEvents.CLIENT_STOPPING.register(mc -> setBright(mc, false));
    }

    private void tick(MinecraftClient mc) {
        while (menuKey.wasPressed()) mc.setScreen(new MenuScreen());
        if (Config.on("ToggleSprint")) {
            mc.options.sprintKey.setPressed(true);
            sprinting = true;
        } else if (sprinting) {
            mc.options.sprintKey.setPressed(false);
            sprinting = false;
        }
        setBright(mc, Config.on("Fullbright"));
    }

    private void setBright(MinecraftClient mc, boolean on) {
        if (on == bright) return;
        if (on) oldGamma = mc.options.getGamma().getValue();
        ((SimpleOptionAccessor) (Object) mc.options.getGamma()).colorado$setValue(on ? 16.0 : oldGamma);
        bright = on;
    }
}
