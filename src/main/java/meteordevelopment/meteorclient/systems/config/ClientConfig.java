package meteordevelopment.meteorclient.systems.config;

import meteordevelopment.meteorclient.MeteorClient;
import meteordevelopment.meteorclient.settings.*;
import meteordevelopment.meteorclient.systems.System;
import meteordevelopment.meteorclient.systems.Systems;
import meteordevelopment.meteorclient.systems.managers.client.SwapManager;
import net.minecraft.nbt.NbtCompound;

public class ClientConfig extends System<ClientConfig> {
  public final Settings settings = new Settings();
  
  private final SettingGroup sgServer = settings.createGroup("Server");
  private final SettingGroup sgClient = settings.createGroup("Client");
  private final SettingGroup sgOther = settings.createGroup("Other");
  
  //Server
  public final Setting<AntiCheat> antiCheat = sgServer.add(new EnumSetting.Builder<AntiCheat>()
          .name("anti-cheat")
          .description("What are the anti-cheaters on the server you play on?")
          .defaultValue(AntiCheat.Vanilla)
          .build());
          
  public final Setting<Boolean> org = sgServer.add(new BoolSetting.Builder()
          .name("2b2t")
          .description("grim v3")
          .defaultValue(false)
          .visible(() -> antiCheat.get() == AntiCheat.GrimV3)
          .build());
  
  public final Setting<Boolean> airPlace = sgServer.add(new BoolSetting.Builder()
          .name("grim-v3-air-place")
          .description("Are you use Grim v3 AirPlace")
          .defaultValue(true)
          .visible(() -> antiCheat.get() == AntiCheat.GrimV3)
          .build());
  
  public enum AntiCheat {
    Vanilla,
    //Strict,
    //NCP,
    Grim,
    GrimV3
  }
  
  public final Setting<Boolean> oneHeightPlace = sgServer.add(new BoolSetting.Builder()
          .name("1.13-place")
          .description("Do you use 1.13 place?")
          .defaultValue(true)
          .build());
  
  //Client
  public final Setting<SwapManager.SwapMode> swapMode = sgClient.add(new EnumSetting.Builder<SwapManager.SwapMode>()
          .name("swap")
          .description("How to swap")
          .defaultValue(SwapManager.SwapMode.Auto)
          .build());
          
 public final Setting<Boolean> rotation = sgClient.add(new BoolSetting.Builder()
         .name("rotation")
         .description("Do you use rotation?")
         .defaultValue(false)
         .build());
 
 public final Setting<Boolean> grimSnapRotation = sgClient.add(new BoolSetting.Builder()
         .name("grim-snap-rotation")
         .defaultValue(false)
         .visible(() -> rotation.get())
         .build());

 public final Setting<Boolean> tpsSync = sgClient.add(new BoolSetting.Builder()
         .name("tps-sync")
         .defaultValue(false)
         .visible(() -> rotation.get())
         .build());
 
 public final Setting<Boolean> placeRotation = sgClient.add(new BoolSetting.Builder()
          .name("block-place-rotate")
          .description("Do you use place rotation?")
          .defaultValue(false)
          .visible(() -> rotation.get())
          .build());
          
  public final Setting<Boolean> combatRotation = sgClient.add(new BoolSetting.Builder()
          .name("combat-rotate")
          .description("Do you use Combat rotation?")
          .defaultValue(false)
          .visible(() -> rotation.get())
          .build());
          
  /*
  public final Setting<Boolean> silentRotation = sgClient.add(new BoolSetting.Builder()
          .name("silent-rotation")
          .description("Do you use silent rotation")
          .defaultValue(false)
          .visible(() -> rotation.get())
          .build());
  */
  
  //Other
  public final Setting<Boolean> antiCloseScreen = sgOther.add(new BoolSetting.Builder()
          .name("anti-close-screen")
          .description("for 2b2t module")
          .defaultValue(false)
          .build()); 
  
  public final Setting<Boolean> grimChecker = sgOther.add(new BoolSetting.Builder()
          .name("grim-checker")
          .defaultValue(false)
          .build());
  
  
  public ClientConfig() {
    super("client-config");
  }
  
  public static ClientConfig get() {
    return Systems.get(ClientConfig.class);
  }
  
  @Override
  public NbtCompound toTag() {
    NbtCompound tag = new NbtCompound();
    
    tag.putString("version", MeteorClient.VERSION.toString());
    tag.put("settings", settings.toTag());
    
    return tag;
  }
  
  @Override
  public ClientConfig fromTag(NbtCompound tag) {
    if (tag.contains("settings"))
        settings.fromTag(tag.getCompound("settings"));
        
        return this;
  }
}