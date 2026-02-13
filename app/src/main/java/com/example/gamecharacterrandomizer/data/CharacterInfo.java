package com.example.gamecharacterrandomizer.data;

public class CharacterInfo {
    private final String name;
    private final String role;
    private final int iconResId;

    public CharacterInfo(String name, String role, int iconResId) {
        this.name = name;
        this.role = role;
        this.iconResId = iconResId;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public int getIconResId() {
        return iconResId;
    }
}