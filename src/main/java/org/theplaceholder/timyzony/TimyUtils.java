package org.theplaceholder.timyzony;

import org.bukkit.entity.Player;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class TimyUtils {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("hh:mm a");

    public static String getPlayerTime(Player player) {
        String zoneId =  TimyData.getTimeZone(player);
        if (zoneId == null) {
            return null;
        }

        ZonedDateTime zonedTime = ZonedDateTime.now(ZoneId.of(zoneId));

        return zonedTime.format(FORMATTER);
    }

    public static void updatePlayerTime(Player player) {
        String time = TimyUtils.getPlayerTime(player);
        if (time != null) {
            player.setPlayerListName(player.getName() + " " + time);
        } else {
            player.setPlayerListName(player.getName());
        }
    }
}
