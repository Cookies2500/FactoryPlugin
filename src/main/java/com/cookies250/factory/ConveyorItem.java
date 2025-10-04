package com.cookies250.factory;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.entity.Interaction;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;

public class ConveyorItem {

    private static final float width = 1f;
    private static final float height = 0.03f;

    private Location location;
    private ItemDisplay itemDisplay;
    private Interaction interaction;

    public ConveyorItem(Location location, Material material) {
        World world = location.getWorld();
        ItemDisplay itemDisplay = world.spawn(new Location(world, location.x(), location.y(), location.z(), 0, -90), ItemDisplay.class);
        Interaction interaction = world.spawn(new Location(world, location.x(), location.y(), location.z(), 0, -90), Interaction.class);

        interaction.setInteractionHeight(height);
        interaction.setInteractionWidth(width);
        itemDisplay.setItemStack(new ItemStack(material));
        itemDisplay.setInterpolationDelay(2);

        interaction.setNoPhysics(false);

        this.location = location;
        this.itemDisplay = itemDisplay;
        this.interaction = interaction;
    }

    public void tick() {
        World world = location.getWorld();

    }


    public Location getLocation() {
        return location;
    }

    public void setPosition(Vector vector) {
        Location newLocation = new Location(this.location.getWorld(), vector.getX(), vector.getY(), vector.getZ(), 0, 90);
        setPosition(newLocation);
    }

    public void setPosition(Location location) {
        this.location = location;
        itemDisplay.teleport(location.add(0, height, 0));
        interaction.teleport(location.add(0, 0, 0));
    }
}
