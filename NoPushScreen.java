package nopush.n2;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

/** Proste okno z przyciskiem włączającym i wyłączającym moda. */
public class NoPushScreen extends Screen {
    public NoPushScreen() {
        super(Text.literal("no-push n_2_"));
    }

    private static Text label() {
        return Text.literal("Mod: " + (NoPushConfig.isEnabled() ? "WŁĄCZONY" : "WYŁĄCZONY"));
    }

    @Override
    protected void init() {
        addDrawableChild(ButtonWidget.builder(label(), button -> {
            NoPushConfig.setEnabled(!NoPushConfig.isEnabled());
            button.setMessage(label());
        }).dimensions(this.width / 2 - 100, this.height / 2 - 10, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Zamknij"), button -> this.close())
                .dimensions(this.width / 2 - 100, this.height / 2 + 20, 200, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, this.height / 2 - 40, 0xFFFFFF);
    }
}
