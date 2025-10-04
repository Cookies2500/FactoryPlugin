package com.cookies250.factory;

import com.cookies250.factory.commands.SpawnConveyorItemCommand;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.logging.Logger;

public final class Factory extends JavaPlugin {

    public static Factory instance;

    public static Logger logger;

    @Override
    public void onEnable() {

        Bukkit.clearRecipes();

        instance = this;
        logger = this.getLogger();

        BlockTracker.DATA_FOLDER.mkdirs();

        this.getCommand("spawnconveyoritem").setExecutor(new SpawnConveyorItemCommand());

        getServer().getPluginManager().registerEvents(new Events(), this);
        getServer().getScheduler().scheduleSyncRepeatingTask(this, ConveyorItemManager::tick, 0, 1);


        logger.info("Loaded FactoryPlugin");
    }

    @Override
    public void onDisable() {
        BlockTracker.saveAllFiles();
    }
}
