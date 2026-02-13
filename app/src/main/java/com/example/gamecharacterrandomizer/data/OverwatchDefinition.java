package com.example.gamecharacterrandomizer.data;

import com.example.gamecharacterrandomizer.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OverwatchDefinition implements GameDefinition {

    @Override
    public String getGameId() {
        return "overwatch";
    }

    @Override
    public String getDisplayName() {
        return "Overwatch";
    }

    @Override
    public List<CharacterInfo> getCharacters() {
        List<CharacterInfo> list = new ArrayList<>();
        list.add(new CharacterInfo("Reinhardt", "Tank", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("D.Va", "Tank", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Winston", "Tank", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Tracer", "Damage", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Genji", "Damage", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Sojourn", "Damage", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Mercy", "Support", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Kiriko", "Support", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Lucio", "Support", R.drawable.ic_character_placeholder));
        return list;
    }

    @Override
    public List<String> getRoles() {
        List<String> roles = new ArrayList<>();
        roles.add("Tank");
        roles.add("Damage");
        roles.add("Support");
        return roles;
    }

    @Override
    public Map<String, Integer> getBalancedRoleCounts(int teamSize) {
        Map<String, Integer> counts = new HashMap<>();
        // Overwatch 2 standard is 1 Tank, 2 Damage, 2 Support
        if (teamSize >= 1) counts.put("Tank", 1);
        if (teamSize >= 2) counts.put("Damage", 1);
        if (teamSize >= 3) counts.put("Support", 1);
        if (teamSize >= 4) counts.put("Damage", counts.getOrDefault("Damage", 0) + 1);
        if (teamSize >= 5) counts.put("Support", counts.getOrDefault("Support", 0) + 1);
        return counts;
    }

    @Override
    public int getBackgroundResId() {
        return R.drawable.bg_overwatch;
    }

    @Override
    public int getPrimaryColorResId() {
        return R.color.overwatch_primary;
    }
}