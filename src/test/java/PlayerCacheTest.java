import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Path;
import java.util.Map;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

public class PlayerCacheTest {
    // Test to verify that a Player object can be saved to the cache and then reloaded from disk, ensuring that the caching mechanism works correctly across different instances of PlayerCache
    @Test
    void savesAndReloadsPlayerFromDisk(@TempDir Path tempDir) throws Exception {
        PlayerCache cache = new PlayerCache(tempDir);
        cache.load();
        Player lebron = new Player(
                "1966", "LeBron James", Sport.NBA, "Los Angeles Lakers",
                "F", "23", "2026-27", Map.of("PTS", "17.4", "REB", "6.9"));
        cache.savePlayer(Sport.NBA, "lebron", lebron);
        // Create a brand-new PlayerCache pointing to the same folder to verify disk
        // persistence
        PlayerCache reloaded = new PlayerCache(tempDir);
        reloaded.load();
        Optional<String> id = reloaded.getPlayerId(Sport.NBA, "LEBRON");
        assertEquals(Optional.of("1966"), id);
        Optional<Player> cachedPlayer = reloaded.getPlayerStats(Sport.NBA, "1966");
        assertTrue(cachedPlayer.isPresent());
        assertEquals("LeBron James", cachedPlayer.get().getName());
        assertEquals("17.4", cachedPlayer.get().getStats().get("PTS"));
        // Different sport with the same name should NOT collide
        assertTrue(reloaded.getPlayerId(Sport.NFL, "lebron").isEmpty());
    }
}