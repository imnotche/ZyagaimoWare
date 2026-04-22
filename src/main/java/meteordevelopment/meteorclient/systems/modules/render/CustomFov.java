package meteordevelopment.meteorclient.systems.modules.render;

import meteordevelopment.meteorclient.events.render.GetFovEvent;
import meteordevelopment.meteorclient.settings.*;
import meteordevelopment.meteorclient.systems.modules.Categories;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;

public class CustomFov extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();

    private final Setting<Integer> fov = sgGeneral.add(new IntSetting.Builder()
        .name("fov")
        .description("What the FOV should be.")
        .defaultValue(130)
        .range(0, 358)
        .sliderRange(0, 358)
        .build()
    );

    public CustomFov() {
        super(Categories.Render, "custom-fov", "Overrides the field of view.");
    }

    @EventHandler
    private void onFov(GetFovEvent event) {
        event.fov = fov.get();
    }
}