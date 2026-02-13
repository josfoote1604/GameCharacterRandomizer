package com.example.gamecharacterrandomizer.ui;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.example.gamecharacterrandomizer.data.GameDefinition;

public class ThemeManager {

    public void applyTheme(View root, GameDefinition game) {
        root.setBackgroundResource(game.getBackgroundResId());
        // In a real app, we might iterate children to change colors,
        // but for now let's just apply the background.
    }
}