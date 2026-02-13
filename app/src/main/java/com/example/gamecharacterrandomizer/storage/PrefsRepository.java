package com.example.gamecharacterrandomizer.storage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

public class PrefsRepository {

    private static final String PREFS = "gcr_prefs";
    private static final String KEY_GAME = "selected_game";
    private static final String KEY_RANDOMIZER = "randomizer_type";
    private static final String KEY_NAMES_CURRENT = "current_names";
    private static final String KEY_NAMES_SAVED = "saved_names";
    private static final String KEY_SCREEN = "last_screen";

    private final SharedPreferences prefs;

    public PrefsRepository(Context context) {
        prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public void saveSelectedGame(String gameId) {
        prefs.edit().putString(KEY_GAME, gameId).apply();
    }

    public String loadSelectedGame(String fallback) {
        return prefs.getString(KEY_GAME, fallback);
    }

    public void saveRandomizerType(String type) {
        prefs.edit().putString(KEY_RANDOMIZER, type).apply();
    }

    public String loadRandomizerType(String fallback) {
        return prefs.getString(KEY_RANDOMIZER, fallback);
    }

    public void saveScreen(String screenKey) {
        prefs.edit().putString(KEY_SCREEN, screenKey).apply();
    }

    public String loadScreen(String fallback) {
        return prefs.getString(KEY_SCREEN, fallback);
    }

    public void saveCurrentNames(List<String> names) {
        saveNames(KEY_NAMES_CURRENT, names);
    }

    public List<String> loadCurrentNames() {
        return loadNames(KEY_NAMES_CURRENT);
    }

    public void saveSavedNames(List<String> names) {
        saveNames(KEY_NAMES_SAVED, names);
    }

    public List<String> loadSavedNames() {
        return loadNames(KEY_NAMES_SAVED);
    }

    private void saveNames(String key, List<String> names) {
        prefs.edit().putString(key, TextUtils.join("\n", names)).apply();
    }

    private List<String> loadNames(String key) {
        String flat = prefs.getString(key, "");
        List<String> names = new ArrayList<>();
        if (flat == null || flat.isEmpty()) {
            return names;
        }
        String[] split = flat.split("\\n");
        for (String name : split) {
            if (!name.trim().isEmpty()) {
                names.add(name.trim());
            }
        }
        return names;
    }
}