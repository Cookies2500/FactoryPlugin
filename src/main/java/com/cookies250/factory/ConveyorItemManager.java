package com.cookies250.factory;

import java.util.ArrayList;
import java.util.List;

public class ConveyorItemManager {

    private static final List<ConveyorItem> conveyorItems = new ArrayList<>();

    public ConveyorItemManager() {

    }

    public static void tick() {
        for (ConveyorItem conveyorItem : conveyorItems) {
            conveyorItem.tick();
        }
    }

    public static void registerNewItem(ConveyorItem conveyorItem) {
        conveyorItems.add(conveyorItem);
    }

    public static void clearAll() {
        conveyorItems.clear();
    }
}
