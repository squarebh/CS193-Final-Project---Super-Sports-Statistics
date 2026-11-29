import org.junit.jupiter.api.Test;
import java.io.InputStream;
import static org.junit.jupiter.api.Assertions.*;

public class PlayerParserTest {
    @Test
    void buildsPlayerFromSampleNbaJson() throws Exception {
        try (InputStream is = getClass().getResourceAsStream("/sample-nba-player.json")) {
            assertNotNull(is, "sample-nba-player.json should exist");
            Player player = PlayerParser.parse(is, Sport.NBA);
            assertEquals("1966", player.getId());
            assertEquals("LeBron James", player.getName());
            assertEquals(Sport.NBA, player.getSport());
            assertEquals("23", player.getJersey());
            assertFalse(player.getStats().isEmpty(), "Player stats should not be empty");
            assertEquals("17.4", player.getStats().get("PTS"));
        }
    }

    // Test to ensure that the PlayerParser correctly handles a JSON input with missing stats, verifying that it does not throw an exception and returns a Player object with an empty stats map
    @Test
    void handlesMissingStatsGracefully() throws Exception {
        String minimalJson = """
                {
                  "athlete": {
                    "id": "999",
                    "displayName": "Test Player"
                  }
                }
                """;
        Player player = PlayerParser.parse(minimalJson, Sport.NFL);
        assertEquals("999", player.getId());
        assertEquals("Test Player", player.getName());
        assertEquals("Free Agent", player.getTeam());
        assertTrue(player.getStats().isEmpty());
    }
}