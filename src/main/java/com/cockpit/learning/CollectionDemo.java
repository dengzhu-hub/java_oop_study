package com.cockpit.learning;

import java.util.*;

public final class CollectionDemo {
    private CollectionDemo() {
        // Utility class: do not instantiate.
    }

    public static void run() {
        // List: ordered and allows duplicates.
        List<String> apps = new ArrayList<>();
        apps.add("Launcher");
        apps.add("SystemUI");
        apps.add("Settings");
        apps.add("Launcher");

        // Set: stores unique values.
        Set<String> uniqueApps = new LinkedHashSet<>(apps);

        // Map: key-value pairs; keys are unique.
        Map<String, String> vehicleSignals = new LinkedHashMap<>();
        vehicleSignals.put("VehSpd", "0 km/h");
        vehicleSignals.put("Gear", "P");
        vehicleSignals.put("Ignition", "ON");

        System.out.println("List  = " + apps);
        System.out.println("Set   = " + uniqueApps);
        System.out.println("Map   = " + vehicleSignals);
        System.out.println("Gear  = " + vehicleSignals.get("Gear"));
    }
}
