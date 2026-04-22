package meteordevelopment.meteorclient.systems.modules.movement;

import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Categories;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;

import java.util.Set;
import java.util.HashSet;

public class NoClimb extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();

    private final Setting<Boolean> preventScaffold = sgGeneral.add(new BoolSetting.Builder()
        .name("no-scaffold")
        .description("Prevents climbing scaffolding.")
        .defaultValue(true)
        .build());

    private final Setting<Boolean> preventLadder = sgGeneral.add(new BoolSetting.Builder()
        .name("no-ladder")
        .description("Prevents climbing ladders.")
        .defaultValue(true)
        .build());

    private final Setting<Boolean> preventVine = sgGeneral.add(new BoolSetting.Builder()
        .name("no-vine")
        .description("Prevents climbing vines.")
        .defaultValue(true)
        .build());

    public NoClimb() {
        super(Categories.Movement, "no-climb", "Prevents climbing ladders, vines, and scaffolding.");
    }

    private static final Set<Block> climbBlocks = new HashSet<>();

    static {
        climbBlocks.add(Blocks.LADDER);
        climbBlocks.add(Blocks.VINE);
        climbBlocks.add(Blocks.SCAFFOLDING);
    }

    @EventHandler
    private void onTick(TickEvent.Pre event) {
        if (mc.player == null || mc.world == null) return;

        BlockPos belowPlayer = mc.player.getBlockPos();

        Block block = mc.world.getBlockState(belowPlayer).getBlock();

        if ((block == Blocks.LADDER && preventLadder.get())
            || (block == Blocks.VINE && preventVine.get())
            || (block == Blocks.SCAFFOLDING && preventScaffold.get())) {

            if (mc.player.getVelocity().y > 0) {
                mc.player.setVelocity(mc.player.getVelocity().x, 0.0, mc.player.getVelocity().z);
            }
        }
    }
}