package com.example.gamecharacterrandomizer;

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

    private final List<EditText> playerInputs = new ArrayList<>();
    private final RandomizerEngine randomizerEngine = new RandomizerEngine();
    private final List<RandomizerEngine.Assignment> lastAssignments = new ArrayList<>();

    private String selectedGame = "Smite 2";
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
        applySmiteTheme();
        renderPlayerInputs(loadCurrentNamesFromPrefs());
        updateSelectedGameLabel();
        randomizerSpinner.setSelection(selectedRandomizer.equals(RandomizerEngine.MODE_BALANCED) ? 0 : 1);
        randomizerGroup.check(selectedRandomizer.equals(RandomizerEngine.MODE_BALANCED)
                ? R.id.radioBalanced
                : R.id.radioRandom);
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
            selectedGame = "Smite 2";
            updateSelectedGameLabel();
            applySmiteTheme();
            showScreen("players");
        });

        findViewById(R.id.buttonSelectR6).setOnClickListener(v ->
                Toast.makeText(this, "Rainbow 6 Siege is coming soon.", Toast.LENGTH_SHORT).show());

        findViewById(R.id.buttonSelectOverwatch).setOnClickListener(v ->
                Toast.makeText(this, "Overwatch is coming soon.", Toast.LENGTH_SHORT).show());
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

        if (selectedRandomizer.equals(RandomizerEngine.MODE_RANDOM)) {
            randomizerGroup.check(R.id.radioRandom);
        } else {
            randomizerGroup.check(R.id.radioBalanced);
        }

        lastAssignments.clear();
        lastAssignments.addAll(randomizerEngine.assignSmiteCharacters(names, selectedRandomizer));

        assignmentsContainer.removeAllViews();
        LayoutInflater inflater = LayoutInflater.from(this);

        for (RandomizerEngine.Assignment assignment : lastAssignments) {
            View row = inflater.inflate(R.layout.item_assignment, assignmentsContainer, false);
            ImageView icon = row.findViewById(R.id.assignmentIcon);
            TextView playerName = row.findViewById(R.id.assignmentPlayerName);
            TextView characterInfo = row.findViewById(R.id.assignmentCharacterInfo);

            icon.setImageResource(assignment.iconResId);
            playerName.setText(assignment.playerName);
            characterInfo.setText(getString(
                    R.string.assignment_format,
                    assignment.characterName,
                    assignment.role
            ));

            assignmentsContainer.addView(row);
        }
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
        editor.putString(KEY_GAME, selectedGame);
        editor.putString(KEY_RANDOMIZER, selectedRandomizer);
        editor.putString(KEY_SCREEN, getVisibleScreenKey());
        saveNames(editor, KEY_NAMES_CURRENT, getPlayerNames(true));
        editor.apply();
    }

    private void loadPersistedState() {
        SharedPreferences prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        selectedGame = prefs.getString(KEY_GAME, "Smite 2");
        selectedRandomizer = prefs.getString(KEY_RANDOMIZER, RandomizerEngine.MODE_BALANCED);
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
        selectedGameLabel.setText(getString(R.string.selected_game_value, selectedGame));
    }

    private void applySmiteTheme() {
        View root = findViewById(R.id.rootLayout);
        root.setBackgroundResource(R.drawable.bg_smite);
    }
}
