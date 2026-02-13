package com.example.gamecharacterrandomizer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class RandomizerEngine {

    public static final String MODE_BALANCED = "BALANCED";
    public static final String MODE_RANDOM = "RANDOM";

    private static final String ROLE_GUARDIAN = "Guardian";
    private static final String ROLE_HUNTER = "Hunter";
    private static final String ROLE_MAGE = "Mage";
    private static final String ROLE_WARRIOR = "Warrior";
    private static final String ROLE_ASSASSIN = "Assassin";

    private final Random random = new Random();

    private final List<String> allRoles = Arrays.asList(
            ROLE_GUARDIAN,
            ROLE_HUNTER,
            ROLE_MAGE,
            ROLE_WARRIOR,
            ROLE_ASSASSIN
    );

    private final Map<String, List<String>> smiteCharactersByRole = new HashMap<>();

    public RandomizerEngine() {
        smiteCharactersByRole.put(ROLE_GUARDIAN, Arrays.asList("Ares", "Bacchus", "Ymir", "Athena"));
        smiteCharactersByRole.put(ROLE_HUNTER, Arrays.asList("Anhur", "Hou Yi", "Cernunnos", "Rama"));
        smiteCharactersByRole.put(ROLE_MAGE, Arrays.asList("Ra", "Kukulkan", "Scylla", "Agni"));
        smiteCharactersByRole.put(ROLE_WARRIOR, Arrays.asList("Bellona", "Chaac", "Osiris", "Amaterasu"));
        smiteCharactersByRole.put(ROLE_ASSASSIN, Arrays.asList("Loki", "Thanatos", "Bastet", "Thor"));
    }

    public List<Assignment> assignSmiteCharacters(List<String> playerNames, String mode) {
        if (playerNames == null || playerNames.isEmpty()) {
            return Collections.emptyList();
        }

        List<String> safeNames = new ArrayList<>(playerNames.subList(0, Math.min(playerNames.size(), 5)));
        Collections.shuffle(safeNames, random);

        if (MODE_RANDOM.equals(mode)) {
            return assignRandomComposition(safeNames);
        }
        return assignBalancedComposition(safeNames);
    }

    private List<Assignment> assignBalancedComposition(List<String> names) {
        List<String> roles = new ArrayList<>(allRoles);
        Collections.shuffle(roles, random);
        roles = roles.subList(0, names.size());

        List<Assignment> assignments = new ArrayList<>();
        for (int i = 0; i < names.size(); i++) {
            String role = roles.get(i);
            String character = pickRandomCharacter(role);
            assignments.add(new Assignment(names.get(i), role, character, getRoleIcon(role)));
        }
        return assignments;
    }

    private List<Assignment> assignRandomComposition(List<String> names) {
        List<Assignment> assignments = new ArrayList<>();
        for (String name : names) {
            String role = allRoles.get(random.nextInt(allRoles.size()));
            String character = pickRandomCharacter(role);
            assignments.add(new Assignment(name, role, character, getRoleIcon(role)));
        }
        return assignments;
    }

    private String pickRandomCharacter(String role) {
        List<String> pool = smiteCharactersByRole.get(role);
        if (pool == null || pool.isEmpty()) {
            return "Unknown";
        }
        return pool.get(random.nextInt(pool.size()));
    }

    private int getRoleIcon(String role) {
        switch (role) {
            case ROLE_GUARDIAN:
                return android.R.drawable.ic_lock_idle_lock;
            case ROLE_HUNTER:
                return android.R.drawable.ic_menu_compass;
            case ROLE_MAGE:
                return android.R.drawable.ic_menu_info_details;
            case ROLE_WARRIOR:
                return android.R.drawable.ic_menu_manage;
            case ROLE_ASSASSIN:
                return android.R.drawable.ic_menu_myplaces;
            default:
                return android.R.drawable.ic_menu_help;
        }
    }

    public static class Assignment {
        public final String playerName;
        public final String role;
        public final String characterName;
        public final int iconResId;

        public Assignment(String playerName, String role, String characterName, int iconResId) {
            this.playerName = playerName;
            this.role = role;
            this.characterName = characterName;
            this.iconResId = iconResId;
        }
    }
}
