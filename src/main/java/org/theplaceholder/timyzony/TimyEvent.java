package org.theplaceholder.timyzony;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class TimyEvent implements Listener {

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        TimyUtils.updatePlayerTime(event.getPlayer());
    }
}
