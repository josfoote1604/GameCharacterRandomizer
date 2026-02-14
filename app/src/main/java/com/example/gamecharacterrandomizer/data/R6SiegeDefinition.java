package com.example.gamecharacterrandomizer.data;

import com.example.gamecharacterrandomizer.R;
import com.example.gamecharacterrandomizer.logic.RandomizerEngine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class R6SiegeDefinition implements GameDefinition {

    public static final String ATK_HARD_BREACHER = "Hard Breacher";
    public static final String ATK_ENTRY_FRAGGER = "Entry Fragger";
    public static final String ATK_SUPPORT_ANTI_GADGET = "Support/Anti-Gadget";
    public static final String ATK_SHIELD_OPERATOR = "Shield Operator";
    public static final String ATK_ANTI_ROAMER_INTEL = "Anti-Roamer/Intel";

    public static final String DEF_ANCHOR = "Anchor";
    public static final String DEF_ROAMER = "Roamer";
    public static final String DEF_INTEL_GATHERER = "Intel Gatherer";
    public static final String DEF_TRAP_AREA_DENIAL = "Trap/Area Denial";
    public static final String DEF_ANTI_BREACH_ENTRY = "Anti-Breach/Entry";

    @Override
    public String getGameId() {
        return "r6";
    }

    @Override
    public String getDisplayName() {
        return "Rainbow 6 Siege";
    }

    @Override
    public boolean isDualRole() {
        return true;
    }

    public List<PlayerAssignment> getPlayerAssignments(int teamSize, String mode) {
        if (RandomizerEngine.MODE_BALANCED.equals(mode)) {
            return getBalancedAssignments(teamSize);
        }
        return getRandomAssignments(teamSize);
    }

    private List<PlayerAssignment> getBalancedAssignments(int teamSize) {
        List<CharacterInfo> attackers = getBalancedOperatorPicks(getAttackers(), getTargetAttackerRoles(teamSize));
        List<CharacterInfo> defenders = getBalancedOperatorPicks(getDefenders(), getTargetDefenderRoles(teamSize));

        Collections.shuffle(attackers);
        Collections.shuffle(defenders);

        List<PlayerAssignment> assignments = new ArrayList<>();
        for (int i = 0; i < teamSize; i++) {
            assignments.add(new PlayerAssignment(attackers.get(i), defenders.get(i)));
        }
        return assignments;
    }

    private List<CharacterInfo> getBalancedOperatorPicks(List<CharacterInfo> allOperators, List<String> targetCategories) {
        List<CharacterInfo> pool = new ArrayList<>(allOperators);
        Collections.shuffle(pool);
        List<CharacterInfo> picks = new ArrayList<>();

        for (String category : targetCategories) {
            CharacterInfo pick = null;
            for (CharacterInfo operator : pool) {
                if (operator.getCategories().contains(category)) {
                    pick = operator;
                    break;
                }
            }
            if (pick != null) {
                picks.add(pick);
                pool.remove(pick);
            }
        }

        while (picks.size() < targetCategories.size() && !pool.isEmpty()) {
            picks.add(pool.remove(0));
        }
        return picks;
    }

    private List<String> getTargetAttackerRoles(int teamSize) {
        List<String> roles = new ArrayList<>();
        if (teamSize >= 1) roles.add(ATK_ENTRY_FRAGGER);
        if (teamSize >= 2) roles.add(ATK_HARD_BREACHER);
        if (teamSize >= 3) roles.add(ATK_SUPPORT_ANTI_GADGET);
        if (teamSize >= 4) roles.add(ATK_ANTI_ROAMER_INTEL);
        if (teamSize >= 5) roles.add(ATK_ENTRY_FRAGGER); // Flex role
        return roles;
    }

    private List<String> getTargetDefenderRoles(int teamSize) {
        List<String> roles = new ArrayList<>();
        if (teamSize >= 1) roles.add(DEF_ROAMER);
        if (teamSize >= 2) roles.add(DEF_ANCHOR);
        if (teamSize >= 3) roles.add(DEF_INTEL_GATHERER);
        if (teamSize >= 4) roles.add(DEF_TRAP_AREA_DENIAL);
        if (teamSize >= 5) roles.add(DEF_ANTI_BREACH_ENTRY);
        return roles;
    }

    private List<PlayerAssignment> getRandomAssignments(int teamSize) {
        List<PlayerAssignment> assignments = new ArrayList<>();
        List<CharacterInfo> attackers = new ArrayList<>(getAttackers());
        List<CharacterInfo> defenders = new ArrayList<>(getDefenders());

        Collections.shuffle(attackers);
        Collections.shuffle(defenders);

        for (int i = 0; i < teamSize; i++) {
            if (i >= attackers.size() || i >= defenders.size()) {
                break;
            }
            assignments.add(new PlayerAssignment(attackers.get(i), defenders.get(i)));
        }

        return assignments;
    }

    private List<CharacterInfo> getAttackers() {
        List<CharacterInfo> attackers = new ArrayList<>();
        // Hard Breachers
        attackers.add(new CharacterInfo("Thermite", "Attacker", Arrays.asList(ATK_HARD_BREACHER), R.drawable.ic_character_placeholder));
        attackers.add(new CharacterInfo("Hibana", "Attacker", Arrays.asList(ATK_HARD_BREACHER), R.drawable.ic_character_placeholder));
        attackers.add(new CharacterInfo("Ace", "Attacker", Arrays.asList(ATK_HARD_BREACHER, ATK_ENTRY_FRAGGER), R.drawable.ic_character_placeholder));
        attackers.add(new CharacterInfo("Maverick", "Attacker", Arrays.asList(ATK_HARD_BREACHER), R.drawable.ic_character_placeholder));
        attackers.add(new CharacterInfo("Ram", "Attacker", Arrays.asList(ATK_HARD_BREACHER, ATK_ENTRY_FRAGGER), R.drawable.ic_character_placeholder));

        // Entry Fraggers
        attackers.add(new CharacterInfo("Ash", "Attacker", Arrays.asList(ATK_ENTRY_FRAGGER), R.drawable.ic_character_placeholder));
        attackers.add(new CharacterInfo("Iana", "Attacker", Arrays.asList(ATK_ENTRY_FRAGGER, ATK_ANTI_ROAMER_INTEL), R.drawable.ic_character_placeholder));
        attackers.add(new CharacterInfo("Zofia", "Attacker", Arrays.asList(ATK_ENTRY_FRAGGER, ATK_SUPPORT_ANTI_GADGET), R.drawable.ic_character_placeholder));
        attackers.add(new CharacterInfo("Finka", "Attacker", Arrays.asList(ATK_ENTRY_FRAGGER, ATK_SUPPORT_ANTI_GADGET), R.drawable.ic_character_placeholder));
        attackers.add(new CharacterInfo("Jackal", "Attacker", Arrays.asList(ATK_ENTRY_FRAGGER, ATK_ANTI_ROAMER_INTEL), R.drawable.ic_character_placeholder));
        attackers.add(new CharacterInfo("Amaru", "Attacker", Arrays.asList(ATK_ENTRY_FRAGGER), R.drawable.ic_character_placeholder));
        attackers.add(new CharacterInfo("Nøkk", "Attacker", Arrays.asList(ATK_ENTRY_FRAGGER, ATK_ANTI_ROAMER_INTEL), R.drawable.ic_character_placeholder));
        attackers.add(new CharacterInfo("Ying", "Attacker", Arrays.asList(ATK_ENTRY_FRAGGER), R.drawable.ic_character_placeholder));
        attackers.add(new CharacterInfo("Blackbeard", "Attacker", Arrays.asList(ATK_ENTRY_FRAGGER), R.drawable.ic_character_placeholder));
        attackers.add(new CharacterInfo("Buck", "Attacker", Arrays.asList(ATK_ENTRY_FRAGGER), R.drawable.ic_character_placeholder));
        attackers.add(new CharacterInfo("Sledge", "Attacker", Arrays.asList(ATK_ENTRY_FRAGGER), R.drawable.ic_character_placeholder));
        attackers.add(new CharacterInfo("Glaz", "Attacker", Arrays.asList(ATK_ENTRY_FRAGGER), R.drawable.ic_character_placeholder));

        // Support/Anti-Gadget
        attackers.add(new CharacterInfo("Thatcher", "Attacker", Arrays.asList(ATK_SUPPORT_ANTI_GADGET), R.drawable.ic_character_placeholder));
        attackers.add(new CharacterInfo("Twitch", "Attacker", Arrays.asList(ATK_SUPPORT_ANTI_GADGET), R.drawable.ic_character_placeholder));
        attackers.add(new CharacterInfo("Kali", "Attacker", Arrays.asList(ATK_SUPPORT_ANTI_GADGET), R.drawable.ic_character_placeholder));
        attackers.add(new CharacterInfo("IQ", "Attacker", Arrays.asList(ATK_SUPPORT_ANTI_GADGET), R.drawable.ic_character_placeholder));
        attackers.add(new CharacterInfo("Brava", "Attacker", Arrays.asList(ATK_SUPPORT_ANTI_GADGET), R.drawable.ic_character_placeholder));
        attackers.add(new CharacterInfo("Flores", "Attacker", Arrays.asList(ATK_SUPPORT_ANTI_GADGET), R.drawable.ic_character_placeholder));
        attackers.add(new CharacterInfo("Capitão", "Attacker", Arrays.asList(ATK_SUPPORT_ANTI_GADGET, ATK_ENTRY_FRAGGER), R.drawable.ic_character_placeholder));

        // Shield Operators
        attackers.add(new CharacterInfo("Montagne", "Attacker", Arrays.asList(ATK_SHIELD_OPERATOR), R.drawable.ic_character_placeholder));
        attackers.add(new CharacterInfo("Blitz", "Attacker", Arrays.asList(ATK_SHIELD_OPERATOR, ATK_ENTRY_FRAGGER), R.drawable.ic_character_placeholder));
        attackers.add(new CharacterInfo("Osa", "Attacker", Arrays.asList(ATK_SHIELD_OPERATOR), R.drawable.ic_character_placeholder));
        attackers.add(new CharacterInfo("Fuze", "Attacker", Arrays.asList(ATK_SHIELD_OPERATOR, ATK_ENTRY_FRAGGER), R.drawable.ic_character_placeholder));

        // Anti-Roamer/Intel
        attackers.add(new CharacterInfo("Dokkaebi", "Attacker", Arrays.asList(ATK_ANTI_ROAMER_INTEL), R.drawable.ic_character_placeholder));
        attackers.add(new CharacterInfo("Lion", "Attacker", Arrays.asList(ATK_ANTI_ROAMER_INTEL), R.drawable.ic_character_placeholder));
        attackers.add(new CharacterInfo("Nomad", "Attacker", Arrays.asList(ATK_ANTI_ROAMER_INTEL, DEF_TRAP_AREA_DENIAL), R.drawable.ic_character_placeholder));
        attackers.add(new CharacterInfo("Gridlock", "Attacker", Arrays.asList(ATK_ANTI_ROAMER_INTEL, DEF_TRAP_AREA_DENIAL), R.drawable.ic_character_placeholder));
        attackers.add(new CharacterInfo("Deimos", "Attacker", Arrays.asList(ATK_ANTI_ROAMER_INTEL), R.drawable.ic_character_placeholder));
        attackers.add(new CharacterInfo("Grim", "Attacker", Arrays.asList(ATK_ANTI_ROAMER_INTEL, ATK_SUPPORT_ANTI_GADGET), R.drawable.ic_character_placeholder));
        attackers.add(new CharacterInfo("Sens", "Attacker", Arrays.asList(ATK_SUPPORT_ANTI_GADGET), R.drawable.ic_character_placeholder));
        attackers.add(new CharacterInfo("Zero", "Attacker", Arrays.asList(ATK_ANTI_ROAMER_INTEL, ATK_SUPPORT_ANTI_GADGET), R.drawable.ic_character_placeholder));

        return attackers;
    }

    private List<CharacterInfo> getDefenders() {
        List<CharacterInfo> defenders = new ArrayList<>();
        // Anchors
        defenders.add(new CharacterInfo("Mira", "Defender", Arrays.asList(DEF_ANCHOR, DEF_INTEL_GATHERER), R.drawable.ic_character_placeholder));
        defenders.add(new CharacterInfo("Maestro", "Defender", Arrays.asList(DEF_ANCHOR, DEF_INTEL_GATHERER), R.drawable.ic_character_placeholder));
        defenders.add(new CharacterInfo("Rook", "Defender", Arrays.asList(DEF_ANCHOR), R.drawable.ic_character_placeholder));
        defenders.add(new CharacterInfo("Doc", "Defender", Arrays.asList(DEF_ANCHOR), R.drawable.ic_character_placeholder));
        defenders.add(new CharacterInfo("Smoke", "Defender", Arrays.asList(DEF_ANCHOR, DEF_TRAP_AREA_DENIAL), R.drawable.ic_character_placeholder));
        defenders.add(new CharacterInfo("Kaid", "Defender", Arrays.asList(DEF_ANCHOR, DEF_ANTI_BREACH_ENTRY), R.drawable.ic_character_placeholder));
        defenders.add(new CharacterInfo("Thunderbird", "Defender", Arrays.asList(DEF_ANCHOR), R.drawable.ic_character_placeholder));
        defenders.add(new CharacterInfo("Warden", "Defender", Arrays.asList(DEF_ANCHOR, DEF_ANTI_BREACH_ENTRY), R.drawable.ic_character_placeholder));
        defenders.add(new CharacterInfo("Castle", "Defender", Arrays.asList(DEF_ANCHOR, DEF_ANTI_BREACH_ENTRY), R.drawable.ic_character_placeholder));
        defenders.add(new CharacterInfo("Tachanka", "Defender", Arrays.asList(DEF_ANCHOR, DEF_TRAP_AREA_DENIAL), R.drawable.ic_character_placeholder));

        // Roamers
        defenders.add(new CharacterInfo("Jäger", "Defender", Arrays.asList(DEF_ROAMER, DEF_ANTI_BREACH_ENTRY), R.drawable.ic_character_placeholder));
        defenders.add(new CharacterInfo("Bandit", "Defender", Arrays.asList(DEF_ROAMER, DEF_ANTI_BREACH_ENTRY), R.drawable.ic_character_placeholder));
        defenders.add(new CharacterInfo("Alibi", "Defender", Arrays.asList(DEF_ROAMER, DEF_INTEL_GATHERER), R.drawable.ic_character_placeholder));
        defenders.add(new CharacterInfo("Ela", "Defender", Arrays.asList(DEF_ROAMER, DEF_TRAP_AREA_DENIAL), R.drawable.ic_character_placeholder));
        defenders.add(new CharacterInfo("Vigil", "Defender", Arrays.asList(DEF_ROAMER), R.drawable.ic_character_placeholder));
        defenders.add(new CharacterInfo("Caveira", "Defender", Arrays.asList(DEF_ROAMER, DEF_INTEL_GATHERER), R.drawable.ic_character_placeholder));
        defenders.add(new CharacterInfo("Melusi", "Defender", Arrays.asList(DEF_ROAMER, DEF_TRAP_AREA_DENIAL), R.drawable.ic_character_placeholder));
        defenders.add(new CharacterInfo("Oryx", "Defender", Arrays.asList(DEF_ROAMER), R.drawable.ic_character_placeholder));

        // Intel Gatherers
        defenders.add(new CharacterInfo("Valkyrie", "Defender", Arrays.asList(DEF_INTEL_GATHERER), R.drawable.ic_character_placeholder));
        defenders.add(new CharacterInfo("Mozzie", "Defender", Arrays.asList(DEF_INTEL_GATHERER, DEF_ROAMER), R.drawable.ic_character_placeholder));
        defenders.add(new CharacterInfo("Echo", "Defender", Arrays.asList(DEF_INTEL_GATHERER, DEF_ANCHOR), R.drawable.ic_character_placeholder));
        defenders.add(new CharacterInfo("Pulse", "Defender", Arrays.asList(DEF_INTEL_GATHERER), R.drawable.ic_character_placeholder));
        defenders.add(new CharacterInfo("Solis", "Defender", Arrays.asList(DEF_INTEL_GATHERER, DEF_ROAMER), R.drawable.ic_character_placeholder));
        defenders.add(new CharacterInfo("Clash", "Defender", Arrays.asList(DEF_INTEL_GATHERER, DEF_TRAP_AREA_DENIAL), R.drawable.ic_character_placeholder));

        // Trap/Area Denial
        defenders.add(new CharacterInfo("Lesion", "Defender", Arrays.asList(DEF_TRAP_AREA_DENIAL), R.drawable.ic_character_placeholder));
        defenders.add(new CharacterInfo("Frost", "Defender", Arrays.asList(DEF_TRAP_AREA_DENIAL), R.drawable.ic_character_placeholder));
        defenders.add(new CharacterInfo("Kapkan", "Defender", Arrays.asList(DEF_TRAP_AREA_DENIAL), R.drawable.ic_character_placeholder));
        defenders.add(new CharacterInfo("Goyo", "Defender", Arrays.asList(DEF_TRAP_AREA_DENIAL), R.drawable.ic_character_placeholder));
        defenders.add(new CharacterInfo("Fenrir", "Defender", Arrays.asList(DEF_TRAP_AREA_DENIAL), R.drawable.ic_character_placeholder));
        defenders.add(new CharacterInfo("Tubarão", "Defender", Arrays.asList(DEF_TRAP_AREA_DENIAL, DEF_ANTI_BREACH_ENTRY), R.drawable.ic_character_placeholder));
        defenders.add(new CharacterInfo("Azami", "Defender", Arrays.asList(DEF_TRAP_AREA_DENIAL), R.drawable.ic_character_placeholder));
        defenders.add(new CharacterInfo("Thorn", "Defender", Arrays.asList(DEF_TRAP_AREA_DENIAL), R.drawable.ic_character_placeholder));

        // Anti-Breach/Entry
        defenders.add(new CharacterInfo("Mute", "Defender", Arrays.asList(DEF_ANTI_BREACH_ENTRY, DEF_ANCHOR), R.drawable.ic_character_placeholder));
        defenders.add(new CharacterInfo("Wamai", "Defender", Arrays.asList(DEF_ANTI_BREACH_ENTRY), R.drawable.ic_character_placeholder));
        defenders.add(new CharacterInfo("Aruni", "Defender", Arrays.asList(DEF_ANTI_BREACH_ENTRY, DEF_ANCHOR), R.drawable.ic_character_placeholder));

        return defenders;
    }

    @Override
    public List<CharacterInfo> getCharacters() {
        List<CharacterInfo> allCharacters = new ArrayList<>();
        allCharacters.addAll(getAttackers());
        allCharacters.addAll(getDefenders());
        return allCharacters;
    }

    @Override
    public List<String> getRoles() {
        List<String> roles = new ArrayList<>();
        roles.add("Attacker");
        roles.add("Defender");
        return roles;
    }

    @Override
    public int getBackgroundResId() {
        return R.drawable.bg_r6;
    }

    @Override
    public int getPrimaryColorResId() {
        return R.color.r6_primary;
    }

    @Override
    public java.util.Map<String, Integer> getBalancedRoleCounts(int teamSize) {
        return null;
    }

    public static class PlayerAssignment {
        private final CharacterInfo attacker;
        private final CharacterInfo defender;

        public PlayerAssignment(CharacterInfo attacker, CharacterInfo defender) {
            this.attacker = attacker;
            this.defender = defender;
        }

        public CharacterInfo getAttacker() {
            return attacker;
        }

        public CharacterInfo getDefender() {
            return defender;
        }
    }
}
