package com.cookies250.factory;

import org.bukkit.World;

public class CustomBlockData {

    World world;
    int x;
    int y;
    int z;

    double health;
    String owner;

    public CustomBlockData(World world, int x, int y, int z, double health, String owner) {
        this.world = world;
        this.x = x;
        this.y = y;
        this.z = z;
        this.health = health;
        this.owner = owner;
    }

    public World getWorld() {
        return world;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getZ() {
        return z;
    }

    public double getHealth() {
        return health;
    }

    public String getOwner() {
        return owner;
    }
}
