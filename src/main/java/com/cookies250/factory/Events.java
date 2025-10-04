package com.cookies250.factory;

import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

public class Events implements Listener {


    @EventHandler (priority = EventPriority.MONITOR) // Monitor assumes you will not cancel the block
    public void blockPlace(BlockPlaceEvent e) {
        if (e.isCancelled()) return;

        Player player = e.getPlayer();
        Block block = e.getBlock();
        PersistentDataContainer dataContainer = block.getChunk().getPersistentDataContainer();

        String keyString = String.format("data-%d-%d-%d", block.getX(), block.getY(), block.getZ());

        CustomBlockData blockData = new CustomBlockData(
                player.getWorld(),
                block.getX(),
                block.getY(),
                block.getZ(),
                5,
                player.getUniqueId().toString()
        );

        dataContainer.set(
                new NamespacedKey(Factory.instance, keyString + "-health"),
                PersistentDataType.DOUBLE,
                blockData.health
        );
        dataContainer.set(
                new NamespacedKey(Factory.instance, keyString + "-owner"),
                PersistentDataType.STRING,
                blockData.owner
        );
    }

    @EventHandler
    public void blockBreak(BlockBreakEvent e) {
        if (e.isCancelled()) return;

        Player player = e.getPlayer();
        Block block = e.getBlock();
        PersistentDataContainer dataContainer = block.getChunk().getPersistentDataContainer();

        String keyString = String.format("data-%d-%d-%d", block.getX(), block.getY(), block.getZ());

        NamespacedKey healthKey = new NamespacedKey(Factory.instance, keyString + "-health");
        NamespacedKey ownerKey = new NamespacedKey(Factory.instance, keyString + "-owner");


        if (!dataContainer.has(healthKey)) {
            Bukkit.broadcast(Component.text("You cannot break this block"));
            e.setCancelled(true);
            return;
        }



        double health = dataContainer.get(healthKey, PersistentDataType.DOUBLE);
        health = health - 1;
        Bukkit.broadcast(Component.text("Block health is " + health));

        if (health > 0) {
            dataContainer.set(healthKey, PersistentDataType.DOUBLE, health);
            e.setCancelled(true);
            return;
        }

        dataContainer.remove(healthKey);
        dataContainer.remove(ownerKey);
    }
}
