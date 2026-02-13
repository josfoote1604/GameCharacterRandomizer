package com.example.gamecharacterrandomizer.data;

import com.example.gamecharacterrandomizer.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class R6SiegeDefinition implements GameDefinition {

    @Override
    public String getGameId() {
        return "r6";
    }

    @Override
    public String getDisplayName() {
        return "Rainbow 6 Siege";
    }

    @Override
    public List<CharacterInfo> getCharacters() {
        List<CharacterInfo> list = new ArrayList<>();
        list.add(new CharacterInfo("Sledge", "Attacker", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Ash", "Attacker", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Thermite", "Attacker", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Thatcher", "Attacker", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Hibana", "Attacker", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Mute", "Defender", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Smoke", "Defender", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Castle", "Defender", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Pulse", "Defender", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Jager", "Defender", R.drawable.ic_character_placeholder));
        return list;
    }

    @Override
    public List<String> getRoles() {
        List<String> roles = new ArrayList<>();
        roles.add("Attacker");
        roles.add("Defender");
        return roles;
    }

    @Override
    public Map<String, Integer> getBalancedRoleCounts(int teamSize) {
        Map<String, Integer> counts = new HashMap<>();
        // In R6, you usually play as either all Attackers or all Defenders in a round.
        // However, for "balanced" in this app's context, let's just split them.
        int attackers = teamSize / 2 + (teamSize % 2);
        int defenders = teamSize - attackers;
        if (attackers > 0) counts.put("Attacker", attackers);
        if (defenders > 0) counts.put("Defender", defenders);
        return counts;
    }

    @Override
    public int getBackgroundResId() {
        return R.drawable.bg_r6;
    }

    @Override
    public int getPrimaryColorResId() {
        return R.color.r6_primary;
    }
}