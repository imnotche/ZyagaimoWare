package meteordevelopment.meteorclient.gui.themes.zyagaimoware.widgets;

import meteordevelopment.meteorclient.gui.renderer.GuiRenderer;
import meteordevelopment.meteorclient.gui.themes.zyagaimoware.ZyagaimoWareWidget;
import meteordevelopment.meteorclient.gui.widgets.WTooltip;

public class WZyagaimoWareTooltip extends WTooltip implements ZyagaimoWareWidget {
    public WZyagaimoWareTooltip(String text) {
        super(text);
    }

    @Override
    protected void onRender(GuiRenderer renderer, double mouseX, double mouseY, double delta) {
        renderer.quad(this, theme().backgroundColor.get());
    }
}
