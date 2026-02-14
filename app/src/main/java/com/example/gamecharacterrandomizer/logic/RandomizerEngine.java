package com.example.gamecharacterrandomizer.logic;

import com.example.gamecharacterrandomizer.data.CharacterInfo;
import com.example.gamecharacterrandomizer.data.GameDefinition;
import com.example.gamecharacterrandomizer.data.R6SiegeDefinition;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class RandomizerEngine {

    public static final String MODE_BALANCED = "balanced";
    public static final String MODE_RANDOM = "random";

    public static class Assignment {
        private final String playerName;
        private final List<CharacterInfo> characters;

        public Assignment(String playerName, CharacterInfo character) {
            this.playerName = playerName;
            this.characters = Collections.singletonList(character);
        }

        public Assignment(String playerName, List<CharacterInfo> characters) {
            this.playerName = playerName;
            this.characters = characters;
        }

        public String getPlayerName() {
            return playerName;
        }

        public List<CharacterInfo> getCharacters() {
            return characters;
        }

        public CharacterInfo getCharacter() {
            if (characters != null && !characters.isEmpty()) {
                return characters.get(0);
            }
            return null;
        }
    }

    public List<Assignment> assign(GameDefinition game, List<String> players, String mode) {
        if (game.isDualRole() && game instanceof R6SiegeDefinition) {
            return assignDualRoles((R6SiegeDefinition) game, players, mode);
        }

        if (MODE_BALANCED.equals(mode)) {
            return assignBalanced(game, players);
        }
        return assignRandom(game, players);
    }

    private List<Assignment> assignDualRoles(R6SiegeDefinition game, List<String> players, String mode) {
        List<R6SiegeDefinition.PlayerAssignment> playerAssignments = game.getPlayerAssignments(players.size(), mode);
        List<Assignment> results = new ArrayList<>();
        for (int i = 0; i < players.size(); i++) {
            List<CharacterInfo> characters = new ArrayList<>();
            characters.add(playerAssignments.get(i).getAttacker());
            characters.add(playerAssignments.get(i).getDefender());
            results.add(new Assignment(players.get(i), characters));
        }
        return results;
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
        if (roleCounts == null || roleCounts.isEmpty()) {
            return assignRandom(game, players);
        }

        List<CharacterInfo> pool = new ArrayList<>(game.getCharacters());
        Collections.shuffle(pool);

        List<CharacterInfo> picks = new ArrayList<>();
        for (String role : roleCounts.keySet()) {
            Integer count = roleCounts.get(role);
            if (count == null) continue;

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
