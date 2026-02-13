package com.example.gamecharacterrandomizer;

import org.junit.Test;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import com.example.gamecharacterrandomizer.data.Smite2Definition;
import com.example.gamecharacterrandomizer.logic.RandomizerEngine;

public class RandomizerEngineTest {

    @Test
    public void balancedModeAssignsUniqueRolesForFivePlayers() {
        RandomizerEngine engine = new RandomizerEngine();
        List<RandomizerEngine.Assignment> assignments = engine.assign(
                new Smite2Definition(),
                Arrays.asList("A", "B", "C", "D", "E"),
                RandomizerEngine.MODE_BALANCED
        );

        assertEquals(5, assignments.size());

        Set<String> roles = new HashSet<>();
        for (RandomizerEngine.Assignment assignment : assignments) {
            roles.add(assignment.getCharacter().getRole());
        }

        assertEquals(5, roles.size());
    }

    @Test
    public void randomModeAssignsEveryPlayer() {
        RandomizerEngine engine = new RandomizerEngine();
        List<RandomizerEngine.Assignment> assignments = engine.assign(
                new Smite2Definition(),
                Arrays.asList("A", "B", "C"),
                RandomizerEngine.MODE_RANDOM
        );

        assertEquals(3, assignments.size());
        for (RandomizerEngine.Assignment assignment : assignments) {
            assertTrue(!assignment.getCharacter().getName().isEmpty());
            assertTrue(!assignment.getCharacter().getRole().isEmpty());
        }
    }
}
