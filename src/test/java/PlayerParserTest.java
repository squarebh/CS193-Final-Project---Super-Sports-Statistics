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
}