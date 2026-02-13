package com.example.gamecharacterrandomizer.logic;

import com.example.gamecharacterrandomizer.data.CharacterInfo;
import com.example.gamecharacterrandomizer.data.GameDefinition;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class RandomizerEngine {

    public static final String MODE_BALANCED = "balanced";
    public static final String MODE_RANDOM = "random";

    public static class Assignment {
        private final String playerName;
        private final CharacterInfo character;

        public Assignment(String playerName, CharacterInfo character) {
            this.playerName = playerName;
            this.character = character;
        }

        public String getPlayerName() {
            return playerName;
        }

        public CharacterInfo getCharacter() {
            return character;
        }
    }

    public List<Assignment> assign(GameDefinition game, List<String> players, String mode) {
        if (MODE_BALANCED.equals(mode)) {
            return assignBalanced(game, players);
        }
        return assignRandom(game, players);
    }

    private List<Assignment> assignRandom(GameDefinition game, List<String> players) {
        List<CharacterInfo> pool = new ArrayList<>(game.getCharacters());
        Collections.shuffle(pool);
        List<Assignment> results = new ArrayList<>();

        for (int i = 0; i < players.size(); i++) {
            CharacterInfo character = pool.get(i % pool.size());
            results.add(new Assignment(players.get(i), character));
        }
        return results;
    }

    private List<Assignment> assignBalanced(GameDefinition game, List<String> players) {
        Map<String, Integer> roleCounts = game.getBalancedRoleCounts(players.size());
        if (roleCounts.isEmpty()) {
            return assignRandom(game, players);
        }

        List<CharacterInfo> pool = new ArrayList<>(game.getCharacters());
        Collections.shuffle(pool);

        List<CharacterInfo> picks = new ArrayList<>();
        for (String role : roleCounts.keySet()) {
            int count = roleCounts.get(role);
            for (CharacterInfo info : pool) {
                if (picks.size() >= players.size()) {
                    break;
                }
                if (role.equals(info.getRole()) && count > 0 && !picks.contains(info)) {
                    picks.add(info);
                    count--;
                }
            }
        }

        while (picks.size() < players.size()) {
            picks.add(pool.get(picks.size() % pool.size()));
        }

        List<Assignment> results = new ArrayList<>();
        for (int i = 0; i < players.size(); i++) {
            results.add(new Assignment(players.get(i), picks.get(i)));
        }
        return results;
    }
}