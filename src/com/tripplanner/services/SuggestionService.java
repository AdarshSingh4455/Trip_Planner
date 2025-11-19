// ------------------------------------------------------------------
// File: src/com/tripplanner/services/SuggestionService.java
package com.tripplanner.services;

import java.util.ArrayList;
import java.util.List;

public class SuggestionService {
    private List<String> popular = new ArrayList<>();
    public SuggestionService() {
        popular.add("Goa"); popular.add("Manali"); popular.add("Jaipur"); popular.add("Shimla"); popular.add("Nainital");
    }

    public List<String> suggestDestinations(String query) {
        List<String> out = new ArrayList<>();
        for (String d : popular) if (d.toLowerCase().contains(query.toLowerCase())) out.add(d);
        if (out.isEmpty()) return popular.subList(0, Math.min(popular.size(), 5));
        return out;
    }

    public List<String> suggestActivities(String destination) {
        List<String> acts = new ArrayList<>();
        if (destination.equalsIgnoreCase("goa")) { acts.add("Beach"); acts.add("Water Sports"); }
        else if (destination.equalsIgnoreCase("manali")) { acts.add("Trekking"); acts.add("Sightseeing"); }
        else { acts.add("Sightseeing"); acts.add("Local Food"); }
        return acts;
    }
}