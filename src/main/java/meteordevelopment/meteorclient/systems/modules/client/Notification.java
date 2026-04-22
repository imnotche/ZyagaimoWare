/*package meteordevelopment.meteorclient.systems.modules.client

public class MovementFix extends Module {
  private final SettingGroup sgJoin = settings.createGroup("Join");
  private final SettingGroup sgPop = settings.createGroup("TotemPop");
  
  //join-leave
  private final Setting<Boolean> joinLeave = sgJoin.add(new BoolSetting.Builder()
          .name("join-leave")
          .description("Player join and leave notification")
          .defaultValue(false)
          .build());
  
  private final Setting<Boolean> onlyFriend = sgJoin.add(new BoolSetting.Builder()
          .name("önly-friend")
          .description("notification friend only")
          .defaultValue(false)
          .visible(() -> joinLeave.get())
          .build());
  
  private final Setting<Boolean> onlyEnemy = sgJoin.add(new BoolSetting.Builder()
          .name("only-enemy")
          .defaultValue("notification enemy only")
          .defaultValue(false)
          .visible(() -> joinLeave.get())
          .build());
  
  private final Setting<Boolean> Pop = sgPop.add(new BoolSetting.Builder()
          .name("totem-pop")
          .defaultValue(false)
          .build();
  
  private final Setting<Boolean> self = sgPop.add(new BoolSetting.Builder()
          .name("self")
          .defaultValue(false)
          .visible(() -> Pop.get())
          .build());
  
  private final Setting<Boolean> ignoreNaked = sgPop.add(new BoolSetting.Builder()
          .name("ignore-naked")
          .defaultValue(false)
          .visible(() -> Pop.get())
          .build());
  
  private Setting<Boolean> ignoreFriend = sgPop.add(new BoolSetting.Builder()
          .name("ignore-friend")
          .defaultValue(false)
          .visible(() -> Pop.get())
          .build());
}*/