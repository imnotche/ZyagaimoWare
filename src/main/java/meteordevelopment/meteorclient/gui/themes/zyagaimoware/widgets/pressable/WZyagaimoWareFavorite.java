package meteordevelopment.meteorclient.gui.themes.zyagaimoware.widgets.pressable;

import meteordevelopment.meteorclient.gui.themes.zyagaimoware.ZyagaimoWareWidget;
import meteordevelopment.meteorclient.gui.widgets.pressable.WFavorite;
import meteordevelopment.meteorclient.utils.render.color.Color;

public class WZyagaimoWareFavorite extends WFavorite implements ZyagaimoWareWidget {
    public WZyagaimoWareFavorite(boolean checked) {
        super(checked);
    }

    @Override
    protected Color getColor() {
        return theme().favoriteColor.get();
    }
}
