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
        list.add(new CharacterInfo("Achilles", "Warrior", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Agni", "Mage", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Aladdin", "Assassin", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Amaterasu", "Warrior", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Anhur", "Hunter", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Anubis", "Mage", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Aphrodite", "Mage", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Apollo", "Hunter", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Ares", "Guardian", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Artemis", "Hunter", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Artio", "Guardian", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Athena", "Guardian", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Awilix", "Assassin", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Bacchus", "Guardian", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Baron Samedi", "Mage", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Bellona", "Warrior", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Cabrakan", "Guardian", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Cerberus", "Guardian", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Cernunnos", "Hunter", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Chaac", "Warrior", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Charon", "Guardian", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Chiron", "Hunter", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Cupid", "Hunter", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Da Ji", "Assassin", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Danzaburou", "Hunter", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Discordia", "Mage", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Eset", "Mage", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Fenrir", "Assassin", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Ganesha", "Guardian", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Geb", "Guardian", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Gilgamesh", "Warrior", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Guan Yu", "Warrior", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Hades", "Mage", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Hecate", "Mage", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Hercules", "Warrior", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Hou Yi", "Hunter", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Hua Mulan", "Warrior", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Hun Batz", "Assassin", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Ishtar", "Hunter", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Izanami", "Hunter", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Janus", "Mage", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Jing Wei", "Hunter", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Jormungandr", "Guardian", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Kali", "Assassin", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Khepri", "Guardian", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Kukulkan", "Mage", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Loki", "Assassin", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Medusa", "Hunter", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Mercury", "Assassin", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Merlin", "Mage", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Mordred", "Warrior", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Morgan Le Fay", "Mage", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Ne Zha", "Assassin", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Neith", "Hunter", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Nemesis", "Assassin", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Nu Wa", "Mage", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Nut", "Hunter", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Odin", "Warrior", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Osiris", "Warrior", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Pele", "Assassin", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Poseidon", "Mage", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Princess Bari", "Mage", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Ra", "Mage", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Rama", "Hunter", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Ratatoskr", "Assassin", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Scylla", "Mage", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Sobek", "Guardian", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Sol", "Mage", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Sun Wukong", "Warrior", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Susano", "Assassin", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Sylvanus", "Guardian", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Thanatos", "Assassin", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("The Morrigan", "Mage", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Thor", "Assassin", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Tsukuyomi", "Assassin", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Ullr", "Hunter", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Vulcan", "Mage", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Xbalanque", "Hunter", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Yemoja", "Guardian", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Ymir", "Guardian", R.drawable.ic_character_placeholder));
        list.add(new CharacterInfo("Zeus", "Mage", R.drawable.ic_character_placeholder));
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
