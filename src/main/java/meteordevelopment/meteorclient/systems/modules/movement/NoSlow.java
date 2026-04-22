package meteordevelopment.meteorclient.systems.modules.movement;

import net.minecraft.block.*;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.DeathScreen;
import net.minecraft.client.gui.screen.ingame.SignEditScreen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.*;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;

import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.*;
import meteordevelopment.meteorclient.systems.modules.Categories;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.systems.modules.Modules;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Blocks;

public class NoSlow extends Module {
    private final SettingGroup sgAntiCheat = settings.createGroup("AntiCheat");
    private final SettingGroup sgNoSlow = settings.createGroup("NoSlow");
    private final SettingGroup sgNoSlowBlock = settings.createGroup("NoSlowBlocks");
    
    //AntiCheat
    private final Setting<Boolean> clientConfigSync = sgAntiCheat.add(new BoolSetting.Builder()
            .name("client-config-sync")
            .description("Do you want sync to client config?")
            .defaultValue(true)
            .build());
            
    private final Setting<Boolean> grim = sgAntiCheat.add(new BoolSetting.Builder()
            .name("grim")
            .description("Is the server anti-cheat Grim?")
            .defaultValue(true)
            .visible(() -> !clientConfigSync.get())
            .build());
            
    private final Setting<Boolean> newGrim = sgAntiCheat.add(new BoolSetting.Builder()
            .name("grim-v3")
            .description("Is the server anti-cheat GrimV3?")
            .defaultValue(false)
            .visible(() -> !clientConfigSync.get() && grim.get())
            .build());
            
    //NoSlow Main
    private final Setting<Boolean> gui = sgNoSlow.add(new BoolSetting.Builder()
            .name("GUI")
            .description("Allows the player to move while in GUI")
            .defaultValue(true)
            .build());
    
    private final Setting<Boolean> item = sgNoSlow.add(new BoolSetting.Builder()
            .name("items")
            .description("Whether or not using item will slow you.")
            .defaultValue(true)
            .build());
    
    private final Setting<Boolean> craw = sgNoSlow.add(new BoolSetting.Builder()
            .name("craw")
            .description("Anti crawing slow down")
            .defaultValue(true)
            .build());
    
    private final Setting<Boolean> sneak = sgNoSlow.add(new BoolSetting.Builder()
            .name("sneak")
            .description("Whether or not sneaking will not slow you down.")
            .defaultValue(false)
            .build());
    
    //NoSlow Blocks
    private final Setting<Boolean> web = sgNoSlowBlock.add(new BoolSetting.Builder()
            .name("web")
            .description("Whether or not cobwebs wile not slow you down.")
            .defaultValue(false)
            .build());
    
    private final Setting<Boolean> slimeBlock = sgNoSlowBlock.add(new BoolSetting.Builder()
            .name("slime-block")
            .description("Whether or not slime blocks will not slow you down.")
            .defaultValue(false)
            .build());
    
    private final Setting<Boolean> soulSand = sgNoSlowBlock.add(new BoolSetting.Builder()
            .name("soul-sand")
            .description("Whether or not soul sand will not slow you down.")
            .defaultValue(false)
            .build());
    
    private final Setting<Boolean> honeyBlock = sgNoSlowBlock.add(new BoolSetting.Builder()
            .name("honey-block")
            .description("Whether or not honey blocks will not slow you down.")
            .defaultValue(false)
            .build());
    
    private final Setting<Boolean> berryBush = sgNoSlowBlock.add(new BoolSetting.Builder()
            .name("berry-bush")
            .description("Whether or not berry bushes will not slow you down.")
            .defaultValue(false)
            .build());

    public NoSlow() {
        super(Categories.Movement, "no-slow",
                "Allows you to move normally when using objects that will slow you.");
    }
}
