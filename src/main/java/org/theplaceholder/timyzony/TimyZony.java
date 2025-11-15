package org.theplaceholder.timyzony;

import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class TimyZony extends JavaPlugin {
    private static TimyZony INSTANCE;
    @Override
    public void onEnable() {
        INSTANCE = this;
        saveDefaultConfig();
        TimyData.load();

        TimezoneCommand tzCommand = new TimezoneCommand();
        PluginCommand command = this.getCommand("timezone");
        command.setExecutor(tzCommand);
        command.setTabCompleter(tzCommand);

        getServer().getPluginManager().registerEvents(new TimyEvent(), this);

        getServer().getScheduler().runTaskTimer(
                this, () ->
                this.getServer().getOnlinePlayers().forEach((TimyUtils::updatePlayerTime))
                , 0L, 20*30
        );
    }

    @Override
    public void onDisable() {
        TimyData.save();
    }

    public static TimyZony getInstance() {
        return INSTANCE;
    }
}
