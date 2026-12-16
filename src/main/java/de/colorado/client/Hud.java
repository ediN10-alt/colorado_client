package de.colorado.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.option.KeyBinding;
import java.util.*;

public class Hud {
    public static final Deque<Long> LEFT = new ArrayDeque<>(), RIGHT = new ArrayDeque<>();

    private static int cps(Deque<Long> clicks) {
        long limit = System.currentTimeMillis() - 1000;
        while (!clicks.isEmpty() && clicks.peekFirst() < limit) clicks.removeFirst();
        return clicks.size();
    }

    public static void render(DrawContext ctx) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options.hudHidden || mc.getDebugHud().shouldShowDebugHud()) return;
        List<String> lines = new ArrayList<>();
        if (Config.on("FPS")) lines.add("FPS: " + mc.getCurrentFps());
        if (Config.on("CPS")) lines.add("CPS: " + cps(LEFT) + " | " + cps(RIGHT));
        if (Config.on("Koordinaten"))
            lines.add("XYZ: " + mc.player.getBlockX() + " " + mc.player.getBlockY() + " " + mc.player.getBlockZ());
        if (Config.on("Ping") && mc.getNetworkHandler() != null) {
            PlayerListEntry e = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
            if (e != null) lines.add("Ping: " + e.getLatency() + " ms");
        }
        int y = 5;
        for (String s : lines) {
            ctx.fill(3, y - 2, 7 + mc.textRenderer.getWidth(s), y + 10, 0x90000000);
            ctx.drawTextWithShadow(mc.textRenderer, s, 5, y, 0xFFFFFFFF);
            y += 13;
        }
        if (Config.on("Keystrokes")) {
            y += 4;
            key(ctx, mc, "W", mc.options.forwardKey, 26, y, 20);
            key(ctx, mc, "A", mc.options.leftKey, 5, y + 21, 20);
            key(ctx, mc, "S", mc.options.backKey, 26, y + 21, 20);
            key(ctx, mc, "D", mc.options.rightKey, 47, y + 21, 20);
            key(ctx, mc, "LMB", mc.options.attackKey, 5, y + 42, 30);
            key(ctx, mc, "RMB", mc.options.useKey, 36, y + 42, 31);
            key(ctx, mc, "SPACE", mc.options.jumpKey, 5, y + 63, 62);
        }
    }

    private static void key(DrawContext ctx, MinecraftClient mc, String label, KeyBinding k, int x, int y, int w) {
        boolean down = k.isPressed();
        ctx.fill(x, y, x + w, y + 20, down ? 0xC0FFFFFF : 0x90000000);
        ctx.drawText(mc.textRenderer, label, x + (w - mc.textRenderer.getWidth(label)) / 2, y + 6,
                down ? 0xFF000000 : 0xFFFFFFFF, false);
    }
}
