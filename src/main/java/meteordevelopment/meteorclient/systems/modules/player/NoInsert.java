package meteordevelopment.meteorclient.systems.modules.player;

import meteordevelopment.meteorclient.events.entity.player.InteractEntityEvent;
import meteordevelopment.meteorclient.events.entity.player.InteractBlockEvent;
import meteordevelopment.meteorclient.settings.*;
import meteordevelopment.meteorclient.systems.modules.Categories;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;

public class NoInsert extends Module {
  
    private final SettingGroup sgGeneral = settings.getDefaultGroup();
    
    private final Setting<Boolean> frame = sgGeneral.add(new BoolSetting.Builder()
        .name("frame")
        .description("Prevents inserting items into item frames.")
        .defaultValue(true)
        .build());

    public NoInsert() {
        super(Categories.Player, "no-insert", "Prevents inserting items into containers.");
    }

    @EventHandler
    private void onInteractEntity(InteractEntityEvent event) {
        if (frame.get() && event.entity instanceof ItemFrameEntity) {
            event.cancel();
            useMainHandItem();
        }
    }

    private void useMainHandItem() {
        if (mc.player != null && mc.interactionManager != null) {
            mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
        }
    }
}