import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.*;

public class JsonParsingTest {

    @Test
    void parsesPlayerNameAndStatFromSampleJson() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        // Loading sample-nba-player.json from src/test/resources to simulate the API response for testing
        try (InputStream is = getClass().getResourceAsStream("/sample-nba-player.json")) {
            assertNotNull(is, "sample-nba-player.json should exist in src/test/resources");

            JsonNode root = mapper.readTree(is); // parsing the JSON content into a tree structure for easy navigation
            JsonNode athlete = root.path("athlete"); // navigating to the "athlete" node in the JSON structure

            // 1. Extract player's name
            String playerName = athlete.path("displayName").asText();
            assertEquals("LeBron James", playerName);

            // 2. Extract one stat (e.g., first stat in statsSummary.statistics)
            JsonNode stats = athlete.path("statsSummary").path("statistics");
            assertTrue(stats.isArray() && !stats.isEmpty(), "statistics array should not be empty");

            JsonNode firstStat = stats.get(0);
            String statLabel = firstStat.path("abbreviation").asText();
            String statValue = firstStat.path("displayValue").asText();

            System.out.println(playerName + " - " + statLabel + ": " + statValue);

            assertFalse(statLabel.isBlank(), "Stat label should not be blank");
            assertFalse(statValue.isBlank(), "Stat value should not be blank");
        }
    }
}