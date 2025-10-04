package com.cookies250.factory;

import com.cookies250.factory.utils.CollisionUtil;
import org.bukkit.FluidCollisionMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.data.type.RespawnAnchor;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Interaction;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;
import org.bukkit.util.VoxelShape;

import java.util.Random;

import static java.lang.Math.abs;

public class ConveyorItem {

    private static final float width = 1f;
    private static final float height = 0.03f;

    Random random = new Random();

    private Location location;
    private Vector velocity = new Vector(random.nextFloat() / 1.25 - 0.4, random.nextFloat() / 1.25 - 0.4, random.nextFloat() / 1.25 - 0.4);;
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

        Vector acceleration = new Vector(0, -0.05, 0);

        velocity = velocity.add(acceleration);
        velocity = velocity.multiply(0.95);

        Vector correctedMovement = collide(interaction.getBoundingBox(), velocity, world);

        setPosition(location.toVector().add(correctedMovement));

    }

    private Vector collide(BoundingBox originalBoundingBox, Vector originalMovement, World world) {
        BoundingBox correctedBoundingBox = originalBoundingBox.clone();

        // double correctedX = collideX(originalBoundingBox, originalMovement.getX(), world);
        // double dx = originalMovement.getX() - correctedX;
        // correctedBoundingBox.shift(new Vector(dx, 0, 0));

        double correctedY = CollisionUtil.collideY(originalBoundingBox, originalMovement.getY(), world);
        double dy = originalMovement.getY() - correctedY;
        if (abs(dy) > 0.00001) {
            velocity = new Vector(velocity.getX(), velocity.getY() * -0.9, velocity.getZ());
        }
        correctedBoundingBox.shift(new Vector(0, dy, 0));

        return new Vector(originalMovement.getX(), correctedY, originalMovement.getZ());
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
