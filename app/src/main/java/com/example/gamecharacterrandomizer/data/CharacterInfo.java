package com.example.gamecharacterrandomizer.data;

import java.util.Collections;
import java.util.List;

public class CharacterInfo {
    private final String name;
    private final String role;
    private final List<String> categories;
    private final int iconResId;

    public CharacterInfo(String name, String role, List<String> categories, int iconResId) {
        this.name = name;
        this.role = role;
        this.categories = categories;
        this.iconResId = iconResId;
    }

    public CharacterInfo(String name, String role, int iconResId) {
        this(name, role, Collections.emptyList(), iconResId);
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public List<String> getCategories() {
        return categories;
    }

    public int getIconResId() {
        return iconResId;
    }
}
