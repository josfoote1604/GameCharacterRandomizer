package com.example.gamecharacterrandomizer.logic;

import com.example.gamecharacterrandomizer.data.GameDefinition;
import java.util.Map;

public class TeamComposer {

    public Map<String, Integer> getBalancedComposition(GameDefinition game, int teamSize) {
        return game.getBalancedRoleCounts(teamSize);
    }
}