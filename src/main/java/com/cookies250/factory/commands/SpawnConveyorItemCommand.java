package com.cookies250.factory.commands;

import com.cookies250.factory.ConveyorItem;
import com.cookies250.factory.ConveyorItemManager;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Interaction;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class SpawnConveyorItemCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {
        if (commandSender instanceof Player player) {
            ConveyorItemManager.registerNewItem(new ConveyorItem(player.getLocation(), Material.NETHERITE_SWORD));
            return true;
        }
        return true;
    }
}
