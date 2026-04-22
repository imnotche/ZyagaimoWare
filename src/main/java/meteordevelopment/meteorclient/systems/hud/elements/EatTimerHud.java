package meteordevelopment.meteorclient.systems.hud.elements;

import meteordevelopment.meteorclient.systems.hud.Hud;
import meteordevelopment.meteorclient.systems.hud.HudElement;
import meteordevelopment.meteorclient.systems.hud.HudElementInfo;
import meteordevelopment.meteorclient.systems.hud.HudRenderer;
import meteordevelopment.meteorclient.utils.render.color.Color;
import net.minecraft.item.Items;

import static meteordevelopment.meteorclient.MeteorClient.mc;

public class EatTimerHud extends HudElement {
    public static final HudElementInfo<EatTimerHud> INFO = new HudElementInfo<>(Hud.GROUP, "eat-timer", "Shows percent progress while eating enchanted golden apples.", EatTimerHud::new);

    public EatTimerHud() {
        super(INFO);
    }

    @Override
    public void render(HudRenderer renderer) {
        if (mc.player == null || !mc.player.isUsingItem()) return;
        if (mc.player.getMainHandStack().getItem() != Items.ENCHANTED_GOLDEN_APPLE) return;

        int max = 32;
        int left = mc.player.getItemUseTimeLeft();
        int percent = Math.min(100, (int) (((max - left) / (double) max) * 100));

        String text = percent + "%";
        double width = renderer.textWidth(text);
        double height = renderer.textHeight();

        setSize(width, height);
        renderer.text(text, x, y, new Color(255, 255, 255), true);
    }
}