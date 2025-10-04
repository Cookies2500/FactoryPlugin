package com.cookies250.factory.utils;

import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.Vector;

public class CollisionUtil {


    public static double collideY(BoundingBox original, double movement, World world) {
        if (movement == 0) return movement;
        BoundingBox expandedBox = original.clone().expandDirectional(0, movement, 0);

        for (int x = (int) Math.floor(expandedBox.getMinX()); x < (int) Math.floor(expandedBox.getMaxX() + 1); x++) {
            for (int y = (int) Math.floor(expandedBox.getMinY()); y < (int) Math.floor(expandedBox.getMaxY() + 1); y++) {
                for (int z = (int) Math.floor(expandedBox.getMinZ()); z < (int) Math.floor(expandedBox.getMaxZ() + 1); z++) {
                    Block block = world.getBlockAt(x, y, z);
                    if (!block.isSolid()) continue;
                    for (BoundingBox voxel : block.getCollisionShape().getBoundingBoxes()) {
                        BoundingBox worldVoxel = voxel.shift(x, y, z);
                        if (expandedBox.overlaps(worldVoxel)) {
                            if (movement > 0) {
                                return worldVoxel.getMinY() - original.getMaxY();
                            } else {
                                return worldVoxel.getMaxY() - original.getMinY();
                            }
                        }
                    }
                }
            }
        }
        return movement;
    }


    private static double collideX(BoundingBox original, double movement, World world) {
        if (movement == 0) return movement;
        BoundingBox expandedBox = original.clone().expandDirectional(movement, 0, 0);

        for (int x = (int) Math.floor(expandedBox.getMinX()); x < (int) Math.floor(expandedBox.getMaxX()); x++) {
            for (int y = (int) Math.floor(expandedBox.getMinY()); y < (int) Math.floor(expandedBox.getMaxY()); y++) {
                for (int z = (int) Math.floor(expandedBox.getMinZ()); z < (int) Math.floor(expandedBox.getMaxZ()); z++) {
                    Block block = world.getBlockAt(x, y, z);
                    if (!block.isSolid()) continue;
                    for (BoundingBox voxel : block.getCollisionShape().getBoundingBoxes()) {
                        BoundingBox worldVoxel = voxel.shift(x, y, z);
                        if (expandedBox.overlaps(worldVoxel)) {
                            if (movement > 0) {
                                return expandedBox.getMaxX() - worldVoxel.getMinX() - original.getWidthX() / 2;
                            } else {
                                return worldVoxel.getMaxX() - expandedBox.getMinX() + original.getWidthX() / 2;
                            }
                        }
                    }
                }
            }
        }
        return movement;
    }
}
