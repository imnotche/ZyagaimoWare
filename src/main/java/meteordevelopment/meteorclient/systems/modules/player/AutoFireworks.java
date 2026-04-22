package meteordevelopment.meteorclient.systems.modules.player;

import meteordevelopment.meteorclient.MeteorClient;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.*;
import meteordevelopment.meteorclient.systems.modules.Categories;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

public class AutoFireworks extends Module {
    public enum Mode {
        Delay, OnlyFirst
    }

    private final SettingGroup sgGeneral = settings.getDefaultGroup();

    private final Setting<Mode> mode = sgGeneral.add(new EnumSetting.Builder<Mode>()
        .name("mode")
        .description("When to use fireworks.")
        .defaultValue(Mode.OnlyFirst)
        .build()
    );

    private final Setting<Integer> delay = sgGeneral.add(new IntSetting.Builder()
        .name("delay")
        .description("Delay in ticks between fireworks in Always mode.")
        .defaultValue(20)
        .visible(() -> mode.get() == Mode.Delay)
        .min(1)
        .sliderMax(240)
        .build()
    );

    private boolean flyingBefore = false;
    private int ticksSinceLastUse = 0;

    public AutoFireworks() {
        super(Categories.Player, "auto-fireworks", "Automatically uses fireworks while flying with elytra.");
    }

    @Override
    public void onActivate() {
        flyingBefore = false;
        ticksSinceLastUse = 0;
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        if (mc.player == null || mc.world == null) return;

        boolean isFlying = mc.player.isFallFlying();

        if (!isFlying) {
            flyingBefore = false;
            return;
        }

        switch (mode.get()) {
            case Delay -> {
                if (ticksSinceLastUse >= delay.get()) {
                    useFirework();
                    ticksSinceLastUse = 0;
                } else {
                    ticksSinceLastUse++;
                }
            }

            case OnlyFirst -> {
                if (!flyingBefore) {
                    useFirework();
                }
            }
        }

        flyingBefore = true;
    }

    private void useFirework() {
        if (MeteorClient.SWAP.beginSwap(Items.FIREWORK_ROCKET, true)) {
          mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
          MeteorClient.SWAP.endSwap(true);
        } else {
          warning("Unable to use the item.");
        }
    }
}