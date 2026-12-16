package de.colorado.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class MenuScreen extends Screen {
    public MenuScreen() { super(Text.literal("Colorado Client")); }

    @Override
    protected void init() {
        for (int i = 0; i < Config.MODS.length; i++) {
            String mod = Config.MODS[i];
            addDrawableChild(ButtonWidget.builder(label(mod), b -> {
                Config.toggle(mod);
                b.setMessage(label(mod));
            }).dimensions(width / 2 - 154 + (i % 2) * 158, 50 + (i / 2) * 24, 150, 20).build());
        }
    }

    private Text label(String mod) {
        return Text.literal(mod + ": " + (Config.on(mod) ? "§aAN" : "§cAUS"));
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        super.render(ctx, mouseX, mouseY, delta);
        ctx.drawCenteredTextWithShadow(textRenderer, title, width / 2, 25, 0xFFFFAA00);
    }

    @Override
    public boolean shouldPause() { return false; }
}
