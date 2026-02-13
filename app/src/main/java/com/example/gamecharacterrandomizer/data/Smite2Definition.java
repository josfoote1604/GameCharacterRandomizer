package com.example.gamecharacterrandomizer.data;

import com.example.gamecharacterrandomizer.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Smite2Definition implements GameDefinition {

    @Override
    public String getGameId() {
        return "smite2";
    }

    @Override
    public String getDisplayName() {
        return "Smite 2";
    }

    @Override
    public List<CharacterInfo> getCharacters() {
        List<CharacterInfo> list = new ArrayList<>();
        list.add(new CharacterInfo("Athena", "Guardian", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Ymir", "Guardian", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Neith", "Hunter", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Anhur", "Hunter", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Ra", "Mage", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Zeus", "Mage", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Bellona", "Warrior", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Chaac", "Warrior", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Loki", "Assassin", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Fenrir", "Assassin", R.drawable.ic_character_placeholder));
        return list;
    }

    @Override
    public List<String> getRoles() {
        List<String> roles = new ArrayList<>();
        roles.add("Guardian");
        roles.add("Hunter");
        roles.add("Mage");
        roles.add("Warrior");
        roles.add("Assassin");
        return roles;
    }

    @Override
    public Map<String, Integer> getBalancedRoleCounts(int teamSize) {
        Map<String, Integer> counts = new HashMap<>();
        if (teamSize >= 1) counts.put("Guardian", 1);
        if (teamSize >= 2) counts.put("Hunter", 1);
        if (teamSize >= 3) counts.put("Mage", 1);
        if (teamSize >= 4) counts.put("Warrior", 1);
        if (teamSize >= 5) counts.put("Assassin", 1);
        return counts;
    }

    @Override
    public int getBackgroundResId() {
        return R.drawable.bg_smite;
    }

    @Override
    public int getPrimaryColorResId() {
        return R.color.smite_primary;
    }
}