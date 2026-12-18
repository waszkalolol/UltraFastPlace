package pl.ultrafastplace;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class FastPlaceScreen extends Screen {
    public FastPlaceScreen() {
        super(Text.literal("UltraFastPlace"));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int centerY = this.height / 2;

        addDrawableChild(ButtonWidget.builder(enabledText(), button -> {
            UltraFastPlaceClient.enabled = !UltraFastPlaceClient.enabled;
            Config.save();
            button.setMessage(enabledText());
        }).dimensions(centerX - 100, centerY - 38, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("-"), button -> {
            UltraFastPlaceClient.delayTicks = Math.max(0, UltraFastPlaceClient.delayTicks - 1);
            Config.save();
            refreshScreen();
        }).dimensions(centerX - 100, centerY - 8, 40, 20).build());

        addDrawableChild(ButtonWidget.builder(delayText(), button -> {}).dimensions(
                centerX - 55, centerY - 8, 110, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("+"), button -> {
            UltraFastPlaceClient.delayTicks = Math.min(4, UltraFastPlaceClient.delayTicks + 1);
            Config.save();
            refreshScreen();
        }).dimensions(centerX + 60, centerY - 8, 40, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Done"), button -> close())
                .dimensions(centerX - 100, centerY + 28, 200, 20).build());
    }

    private Text enabledText() {
        return Text.literal("FastPlace: " + (UltraFastPlaceClient.enabled ? "ON" : "OFF"));
    }

    private Text delayText() {
        return Text.literal("Delay: " + UltraFastPlaceClient.delayTicks + " ticks");
    }

    private void refreshScreen() {
        clearChildren();
        init();
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(textRenderer, "ULTRA FAST PLACE",
                width / 2, height / 2 - 75, 0xFFFFFF);
        context.drawCenteredTextWithShadow(textRenderer,
                "Lower delay = faster client-side attempts",
                width / 2, height / 2 + 58, 0xAAAAAA);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public void close() {
        Config.save();
        if (client != null) {
            client.setScreen(null);
        }
    }
}
