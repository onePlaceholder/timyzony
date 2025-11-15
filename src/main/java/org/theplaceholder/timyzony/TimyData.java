package org.theplaceholder.timyzony;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;

import java.time.DateTimeException;
import java.time.ZoneId;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class TimyData {
    private final static Map<UUID, String> TIMEZONES = new HashMap<>();
    public static boolean setPlayerZone(Player player, String zone) {
        boolean result;
        try {
            ZoneId zoneId = ZoneId.of(zone);
            TIMEZONES.put(player.getUniqueId(), zone);
            save();
            result = true;
        } catch (DateTimeException e) {
            result = false;
        }
        return result;
    }

    public static void removePlayerZone(Player player) {
        TIMEZONES.put(player.getUniqueId(), null);
        save();
    }

    public static void save() {
        TimyZony instance = TimyZony.getInstance();
        FileConfiguration config = instance.getConfig();

        for (UUID uuid : TIMEZONES.keySet()) {
            config.set("timeZones." + uuid.toString(), TIMEZONES.get(uuid));
        }

        instance.saveConfig();
    }

    public static String getTimeZone(Player player) {
        return TIMEZONES.get(player.getUniqueId());
    }

    public static void load() {
        FileConfiguration config = TimyZony.getInstance().getConfig();

        if (config.isConfigurationSection("timeZones")) {
            for (String key : config.getConfigurationSection("timeZones").getKeys(false)) {
                UUID uuid = UUID.fromString(key);
                String value = config.getString("timeZones." + key);
                TIMEZONES.put(uuid, value);
            }
        }

    }
}
