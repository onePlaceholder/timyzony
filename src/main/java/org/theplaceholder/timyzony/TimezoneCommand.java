package org.theplaceholder.timyzony;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.*;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

public class TimezoneCommand implements CommandExecutor, TabCompleter {
    private static final List<String> TIMEZONES = new ArrayList<>(ZoneId.getAvailableZoneIds());
    static {
        TIMEZONES.add("remove");
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        boolean result = false;
        if (sender instanceof Player player) {
            if (args.length == 1) {
                if (args[0].equals("remove")) {
                    TimyData.removePlayerZone(player);
                    TimyUtils.updatePlayerTime(player);
                    result = true;
                } else {
                    result = TimyData.setPlayerZone(player, args[0]);
                    TimyUtils.updatePlayerTime(player);
                }
            }
        }

        return result;
    }

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if (args.length == 1) {
            return TIMEZONES.stream()
                    .filter(s -> s.startsWith(args[0]))
                    .toList();
        } else if (args.length <= 1){
            return TIMEZONES;
        }
        return List.of();
    }
}
