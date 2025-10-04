package com.cookies250.factory;

import com.cookies250.factory.commands.SpawnConveyorItemCommand;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public final class Factory extends JavaPlugin {

    @Override
    public void onEnable() {
        System.out.println("Hello World");
        this.getCommand("spawnconveyoritem").setExecutor(new SpawnConveyorItemCommand());

        Bukkit.getServer().getScheduler().scheduleSyncRepeatingTask(this, ConveyorItemManager::tick, 0, 1);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
