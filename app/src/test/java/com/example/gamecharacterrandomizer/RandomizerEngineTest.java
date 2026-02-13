package com.example.gamecharacterrandomizer;

import org.junit.Test;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class RandomizerEngineTest {

    @Test
    public void balancedModeAssignsUniqueRolesForFivePlayers() {
        RandomizerEngine engine = new RandomizerEngine();
        List<RandomizerEngine.Assignment> assignments = engine.assignSmiteCharacters(
                Arrays.asList("A", "B", "C", "D", "E"),
                RandomizerEngine.MODE_BALANCED
        );

        assertEquals(5, assignments.size());

        Set<String> roles = new HashSet<>();
        for (RandomizerEngine.Assignment assignment : assignments) {
            roles.add(assignment.role);
        }

        assertEquals(5, roles.size());
    }

    @Test
    public void randomModeAssignsEveryPlayer() {
        RandomizerEngine engine = new RandomizerEngine();
        List<RandomizerEngine.Assignment> assignments = engine.assignSmiteCharacters(
                Arrays.asList("A", "B", "C"),
                RandomizerEngine.MODE_RANDOM
        );

        assertEquals(3, assignments.size());
        for (RandomizerEngine.Assignment assignment : assignments) {
            assertTrue(!assignment.characterName.isEmpty());
            assertTrue(!assignment.role.isEmpty());
        }
    }
}
