package com.example.gamecharacterrandomizer.ui;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.example.gamecharacterrandomizer.R;
import com.example.gamecharacterrandomizer.data.CharacterInfo;
import com.example.gamecharacterrandomizer.data.GameDefinition;
import com.example.gamecharacterrandomizer.data.OverwatchDefinition;
import com.example.gamecharacterrandomizer.data.R6SiegeDefinition;
import com.example.gamecharacterrandomizer.data.Smite2Definition;
import com.example.gamecharacterrandomizer.logic.RandomizerEngine;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends Activity {

    private static final String PREFS = "gcr_prefs";
    private static final String KEY_GAME = "selected_game";
    private static final String KEY_RANDOMIZER = "randomizer_type";
    private static final String KEY_NAMES_CURRENT = "current_names";
    private static final String KEY_NAMES_SAVED = "saved_names";
    private static final String KEY_SCREEN = "last_screen";

    private static final int MAX_PLAYERS = 5;

    private View screenGameSelection;
    private View screenPlayerSetup;
    private View screenAssignments;
    private LinearLayout playerInputsContainer;
    private LinearLayout assignmentsContainer;
    private Button buttonAddPlayer;
    private TextView selectedGameLabel;
    private RadioGroup randomizerGroup;
    private Spinner randomizerSpinner;

    private final ThemeManager themeManager = new ThemeManager();
    private final List<EditText> playerInputs = new ArrayList<>();
    private final RandomizerEngine randomizerEngine = new RandomizerEngine();
    private final List<RandomizerEngine.Assignment> lastAssignments = new ArrayList<>();

    private GameDefinition currentGame = new Smite2Definition();
    private String selectedRandomizer = RandomizerEngine.MODE_BALANCED;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bindViews();
        wireGameSelection();
        wirePlayerSetup();
        wireAssignmentActions();

        loadPersistedState();
        renderPlayerInputs(loadCurrentNamesFromPrefs());
        updateSelectedGameLabel();
        randomizerSpinner.setSelection(selectedRandomizer.equals(RandomizerEngine.MODE_BALANCED) ? 0 : 1);
        showScreen(loadScreenFromPrefs());
    }

    @Override
    protected void onPause() {
        super.onPause();
        persistState();
    }

    private void bindViews() {
        screenGameSelection = findViewById(R.id.screenGameSelection);
        screenPlayerSetup = findViewById(R.id.screenPlayerSetup);
        screenAssignments = findViewById(R.id.screenAssignments);

        playerInputsContainer = findViewById(R.id.playerInputsContainer);
        assignmentsContainer = findViewById(R.id.assignmentsContainer);
        buttonAddPlayer = findViewById(R.id.buttonAddPlayer);
        selectedGameLabel = findViewById(R.id.selectedGameLabel);
        randomizerGroup = findViewById(R.id.randomizerGroup);
        randomizerSpinner = findViewById(R.id.randomizerSpinner);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.randomizer_types,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        randomizerSpinner.setAdapter(adapter);
    }

    private void wireGameSelection() {
        findViewById(R.id.buttonSelectSmite).setOnClickListener(v -> {
            currentGame = new Smite2Definition();
            onGameSelected();
        });

        findViewById(R.id.buttonSelectR6).setOnClickListener(v -> {
            currentGame = new R6SiegeDefinition();
            onGameSelected();
        });

        findViewById(R.id.buttonSelectOverwatch).setOnClickListener(v -> {
            currentGame = new OverwatchDefinition();
            onGameSelected();
        });
    }

    private void onGameSelected() {
        updateSelectedGameLabel();
        themeManager.applyTheme(findViewById(android.R.id.content), currentGame);
        randomizerSpinner.setVisibility(View.VISIBLE);
        showScreen("players");
    }

    private void wirePlayerSetup() {
        buttonAddPlayer.setOnClickListener(v -> addPlayerInput(null));

        findViewById(R.id.buttonSaveNames).setOnClickListener(v -> {
            List<String> names = getPlayerNames(true);
            saveNames(KEY_NAMES_SAVED, names);
            Toast.makeText(this, "Player list saved.", Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.buttonLoadNames).setOnClickListener(v -> {
            List<String> names = loadNames(KEY_NAMES_SAVED);
            if (names.isEmpty()) {
                Toast.makeText(this, "No saved names found yet.", Toast.LENGTH_SHORT).show();
                return;
            }
            renderPlayerInputs(names);
            Toast.makeText(this, "Loaded most recently saved player list.", Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.buttonToRandomizer).setOnClickListener(v -> {
            selectedRandomizer = randomizerSpinner.getSelectedItemPosition() == 0
                    ? RandomizerEngine.MODE_BALANCED
                    : RandomizerEngine.MODE_RANDOM;
            if (getPlayerNames(false).isEmpty()) {
                Toast.makeText(this, "Add at least one player.", Toast.LENGTH_SHORT).show();
                return;
            }
            showScreen("assignments");
            assignCharacters();
        });

        findViewById(R.id.buttonBackToGames).setOnClickListener(v -> showScreen("games"));
    }

    private void wireAssignmentActions() {
        randomizerGroup.check(R.id.radioBalanced);
        randomizerGroup.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.radioBalanced) {
                selectedRandomizer = RandomizerEngine.MODE_BALANCED;
            } else {
                selectedRandomizer = RandomizerEngine.MODE_RANDOM;
            }
        });

        if (selectedRandomizer.equals(RandomizerEngine.MODE_RANDOM)) {
            randomizerGroup.check(R.id.radioRandom);
        }

        findViewById(R.id.buttonAssign).setOnClickListener(v -> assignCharacters());
        findViewById(R.id.buttonReshuffle).setOnClickListener(v -> assignCharacters());

        findViewById(R.id.buttonBackToPlayers).setOnClickListener(v -> showScreen("players"));
        findViewById(R.id.buttonBackToGamesFromAssignments).setOnClickListener(v -> showScreen("games"));
    }

    private void assignCharacters() {
        List<String> names = getPlayerNames(false);
        if (names.isEmpty()) {
            Toast.makeText(this, "Please add at least one player.", Toast.LENGTH_SHORT).show();
            return;
        }

        lastAssignments.clear();
        lastAssignments.addAll(randomizerEngine.assign(currentGame, names, selectedRandomizer));

        assignmentsContainer.removeAllViews();
        LayoutInflater inflater = LayoutInflater.from(this);

        for (RandomizerEngine.Assignment assignment : lastAssignments) {
            if (currentGame.isDualRole()) {
                addDualRoleRow(inflater, assignment.getPlayerName(), assignment.getCharacters());
            } else {
                addRow(inflater, assignment.getPlayerName(), assignment.getCharacter());
            }
        }
    }

    private void addDualRoleRow(LayoutInflater inflater, String playerName, List<CharacterInfo> characters) {
        View row = inflater.inflate(R.layout.item_dual_assignment, assignmentsContainer, false);
        TextView playerNameView = row.findViewById(R.id.assignmentPlayerName);
        playerNameView.setText(playerName);

        CharacterInfo attacker = characters.get(0);
        CharacterInfo defender = characters.get(1);

        ImageView attackerIcon = row.findViewById(R.id.attackerIcon);
        TextView attackerName = row.findViewById(R.id.attackerName);
        attackerIcon.setImageResource(attacker.getIconResId());
        attackerName.setText(getString(R.string.assignment_format, attacker.getName(), getFormattedCategories(attacker)));

        ImageView defenderIcon = row.findViewById(R.id.defenderIcon);
        TextView defenderName = row.findViewById(R.id.defenderName);
        defenderIcon.setImageResource(defender.getIconResId());
        defenderName.setText(getString(R.string.assignment_format, defender.getName(), getFormattedCategories(defender)));

        assignmentsContainer.addView(row);
    }

    private String getFormattedCategories(CharacterInfo character) {
        return TextUtils.join(" / ", character.getCategories());
    }

    private void addRow(LayoutInflater inflater, String playerName, CharacterInfo character) {
        View row = inflater.inflate(R.layout.item_assignment, assignmentsContainer, false);
        ImageView icon = row.findViewById(R.id.assignmentIcon);
        TextView playerNameView = row.findViewById(R.id.assignmentPlayerName);
        TextView characterInfo = row.findViewById(R.id.assignmentCharacterInfo);

        icon.setImageResource(character.getIconResId());
        playerNameView.setText(playerName);
        characterInfo.setText(getString(
                R.string.assignment_format,
                character.getName(),
                character.getRole()
        ));

        assignmentsContainer.addView(row);
    }

    private void renderPlayerInputs(List<String> names) {
        playerInputsContainer.removeAllViews();
        playerInputs.clear();

        if (names.isEmpty()) {
            addPlayerInput(null);
            return;
        }

        for (String name : names) {
            if (playerInputs.size() >= MAX_PLAYERS) {
                break;
            }
            addPlayerInput(name);
        }
    }

    private void addPlayerInput(String prefilledName) {
        if (playerInputs.size() >= MAX_PLAYERS) {
            Toast.makeText(this, "Maximum team size is 5 players.", Toast.LENGTH_SHORT).show();
            return;
        }

        View inputRow = LayoutInflater.from(this)
                .inflate(R.layout.item_player_input, playerInputsContainer, false);

        EditText editText = inputRow.findViewById(R.id.playerNameInput);
        editText.setHint(getString(R.string.player_hint, playerInputs.size() + 1));
        if (!TextUtils.isEmpty(prefilledName)) {
            editText.setText(prefilledName);
        }

        playerInputs.add(editText);
        playerInputsContainer.addView(inputRow);
    }

    private List<String> getPlayerNames(boolean includeBlanksAsDefaults) {
        List<String> names = new ArrayList<>();
        int index = 1;
        for (EditText input : playerInputs) {
            String value = input.getText().toString().trim();
            if (value.isEmpty()) {
                if (includeBlanksAsDefaults) {
                    names.add("Player " + index);
                }
            } else {
                names.add(value);
            }
            index++;
        }
        return names;
    }

    private void persistState() {
        SharedPreferences prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString(KEY_GAME, currentGame.getGameId());
        editor.putString(KEY_RANDOMIZER, selectedRandomizer);
        editor.putString(KEY_SCREEN, getVisibleScreenKey());
        saveNames(editor, KEY_NAMES_CURRENT, getPlayerNames(true));
        editor.apply();
    }

    private void loadPersistedState() {
        SharedPreferences prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        String gameId = prefs.getString(KEY_GAME, "smite2");
        if ("r6".equals(gameId)) currentGame = new R6SiegeDefinition();
        else if ("overwatch".equals(gameId)) currentGame = new OverwatchDefinition();
        else currentGame = new Smite2Definition();

        selectedRandomizer = prefs.getString(KEY_RANDOMIZER, RandomizerEngine.MODE_BALANCED);
        themeManager.applyTheme(findViewById(android.R.id.content), currentGame);
    }

    private String loadScreenFromPrefs() {
        SharedPreferences prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        return prefs.getString(KEY_SCREEN, "games");
    }

    private List<String> loadCurrentNamesFromPrefs() {
        return loadNames(KEY_NAMES_CURRENT);
    }

    private List<String> loadNames(String key) {
        SharedPreferences prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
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

    private void saveNames(String key, List<String> names) {
        SharedPreferences prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        saveNames(editor, key, names);
        editor.apply();
    }

    private void saveNames(SharedPreferences.Editor editor, String key, List<String> names) {
        editor.putString(key, TextUtils.join("\n", names));
    }

    private void showScreen(String screen) {
        screenGameSelection.setVisibility("games".equals(screen) ? View.VISIBLE : View.GONE);
        screenPlayerSetup.setVisibility("players".equals(screen) ? View.VISIBLE : View.GONE);
        screenAssignments.setVisibility("assignments".equals(screen) ? View.VISIBLE : View.GONE);
    }

    private String getVisibleScreenKey() {
        if (screenAssignments.getVisibility() == View.VISIBLE) {
            return "assignments";
        }
        if (screenPlayerSetup.getVisibility() == View.VISIBLE) {
            return "players";
        }
        return "games";
    }

    private void updateSelectedGameLabel() {
        selectedGameLabel.setText(getString(R.string.selected_game_value, currentGame.getDisplayName()));
    }

}
