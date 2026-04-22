package meteordevelopment.meteorclient.systems.managers.server;

import meteordevelopment.meteorclient.MeteorClient;
import meteordevelopment.meteorclient.events.packets.PacketEvent;
import meteordevelopment.meteorclient.systems.config.ClientConfig;
import meteordevelopment.meteorclient.events.game.DisconnectEvent;
import meteordevelopment.meteorclient.utils.player.ChatUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.packet.s2c.common.CommonPingS2CPacket;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.util.Formatting;

public class AntiCheatManager {
    public AntiCheatManager() {
        MeteorClient.EVENT_BUS.subscribe(this);
    }
    
    private final int[] transactions = new int[4];
    private int index = 0;
    private boolean isGrim;
    
    private final ClientConfig clientConfig = ClientConfig.get();
    
    private void onDisconnect(final DisconnectEvent event) {
       index = 0;
       isGrim = false;
       for (int i = 0; i < 4; i++) transactions[i] = -1;
       return;
    }
    @EventHandler
    private void onPacket(PacketEvent.Receive event) {
        if (isGrim) return;
        if (!(event.packet instanceof CommonPingS2CPacket packet)) return;

        if (index >= 4) return;

        transactions[index] = packet.getParameter();
        index++;

        if (index == 4) {
            boolean isGrim = true;
            for (int i = 0; i < 4; i++) {
                if (transactions[i] != -i) {
                    isGrim = false;
                    break;
                }
            }
            if (clientConfig.grimChecker.get()) {
              if (isGrim) {
                ChatUtils.forceNextPrefixClass(getClass());
                ChatUtils.sendMsg(this.hashCode(), Formatting.GREEN, "Grim AntiCheat Running");
              } else {
                ChatUtils.forceNextPrefixClass(getClass());
                ChatUtils.sendMsg(this.hashCode(), Formatting.GREEN, "Grim AntiCheat Not Running");
              }
            }

            isGrim = false;
        }
    }
}
