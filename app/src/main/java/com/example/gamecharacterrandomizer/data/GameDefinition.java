package com.example.gamecharacterrandomizer.data;

import java.util.List;
import java.util.Map;

public interface GameDefinition {
    String getGameId();
    String getDisplayName();
    List<CharacterInfo> getCharacters();
    List<String> getRoles();
    Map<String, Integer> getBalancedRoleCounts(int teamSize);
    int getBackgroundResId();
    int getPrimaryColorResId();

    // Default method for R6 to allow for special handling
    default boolean isDualRole() {
        return false;
    }
}
