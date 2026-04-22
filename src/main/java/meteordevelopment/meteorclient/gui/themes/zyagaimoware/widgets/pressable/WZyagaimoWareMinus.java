package meteordevelopment.meteorclient.gui.themes.zyagaimoware.widgets.pressable;

import meteordevelopment.meteorclient.gui.renderer.GuiRenderer;
import meteordevelopment.meteorclient.gui.themes.zyagaimoware.ZyagaimoWareWidget;
import meteordevelopment.meteorclient.gui.widgets.pressable.WMinus;

public class WZyagaimoWareMinus extends WMinus implements ZyagaimoWareWidget {
    @Override
    protected void onRender(GuiRenderer renderer, double mouseX, double mouseY, double delta) {
        double pad = pad();
        double s = theme.scale(3);

        renderBackground(renderer, this, pressed, mouseOver);
        renderer.quad(x + pad, y + height / 2 - s / 2, width - pad * 2, s, theme().minusColor.get());
    }
}
