package com.cookies250.factory;

import org.bukkit.World;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class BlockTracker {

    public static final File DATA_FOLDER = new File(Factory.instance.getDataFolder(), "savedata");

    private static final Map<File, YamlConfiguration> loadedFiles = new HashMap<>();

    private static final Map<WorldBlockPos, CustomBlockData> loadedCustomBlocks = new HashMap<>();


    public static CustomBlockData getBlockData(WorldBlockPos pos) {

        if (!loadedCustomBlocks.containsKey(pos)) {
            Factory.logger.warning("Tried to get data of a block that isn't loaded (world=" + pos.world() +" pos=" + pos.x() + ", " + pos.y() + ", " + pos.z() + ")");
            return null;
        }

        return loadedCustomBlocks.get(pos);
    }

    public static void setBlockData(CustomBlockData block) {

        loadedCustomBlocks.put(new WorldBlockPos(block.getWorld(), block.getX(), block.getY(), block.getZ()), block);

        YamlConfiguration yaml = getYaml(block.getWorld());
        String posPath = block.getWorld() + "." + block.getX() + "." + block.getY() + "." + block.getZ();

        yaml.set(posPath + ".health", block.health);
        yaml.set(posPath + ".owner", block.owner);
    }


    public static boolean loadBlockData(WorldBlockPos pos) {

        YamlConfiguration yaml = getYaml(pos.world());
        String posPath = pos.world() + "." + pos.x() + "." + pos.y() + "." + pos.z();

        if (!yaml.contains(posPath)) return false;

        int health = yaml.getInt(posPath + ".health");

        String owner = yaml.getString(posPath + ".owner");

        loadedCustomBlocks.put(pos, new CustomBlockData(pos.world(), pos.x(), pos.y(), pos.z(), health, owner));
        return true;
    }

    public static void unloadBlockData(WorldBlockPos pos) {

    }


    public static void saveAllFiles() {
        loadedFiles.forEach((file, yaml) -> {
            try {
                yaml.save(file);
            } catch (IOException e) {
                Factory.logger.severe("Failed to save file " + file.getName());
                e.printStackTrace();
            }
        });
    }


    private static YamlConfiguration getYaml(World world) {
        File dataFile = new File(DATA_FOLDER, world.getName() + ".yml");

        if (!dataFile.exists()) {
            Factory.logger.warning(dataFile.getName() + " did not exist");
        }

        if (!loadedFiles.containsKey(dataFile)) {
            loadedFiles.put(dataFile, YamlConfiguration.loadConfiguration(dataFile));
        }

        return loadedFiles.get(dataFile);
    }
}
