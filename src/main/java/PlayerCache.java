import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class PlayerCache {
    private final Path cacheDir;
    private final Path idCacheFile;
    private final Path statsCacheFile;
    private final ObjectMapper mapper;
    private Map<String, String> nameToId = new HashMap<>();
    private Map<String, Player> idToPlayer = new HashMap<>();

    public PlayerCache() {
        this(Path.of("data"));
    }

    public PlayerCache(Path cacheDir) {
        this.cacheDir = cacheDir;
        this.idCacheFile = cacheDir.resolve("player_ids.json");
        this.statsCacheFile = cacheDir.resolve("player_stats.json");
        this.mapper = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT); // Configures the ObjectMapper to produce indented (pretty-printed) JSON output for better readability when saving to files
    }

    public void load() throws IOException {
        Files.createDirectories(cacheDir); // Ensures that the cache directory exists, creating it if necessary, to avoid errors when attempting to read or write cache files
        if (Files.exists(idCacheFile)) { // Checks if the player ID cache file exists from an earlier run, and if so, loads the cached player IDs into memory for quick access during the current session
            nameToId = mapper.readValue(idCacheFile.toFile(), new TypeReference<>() { // Uses a TypeReference to deserialize the JSON content of the player ID cache file into a Map<String, String> for easy lookup of player IDs by name
            });
        }
        if (Files.exists(statsCacheFile)) { // Checks if the player stats cache file exists from an earlier run, and if so, loads the cached player stats into memory for quick access during the current session
            idToPlayer = mapper.readValue(statsCacheFile.toFile(), new TypeReference<>() { // Uses a TypeReference to deserialize the JSON content of the player stats cache file into a Map<String, Player> for easy lookup of Player objects by ID
            });
        }
    }

    public Optional<String> getPlayerId(Sport sport, String playerName) {
        String key = nameKey(sport, playerName);
        return Optional.ofNullable(nameToId.get(key));
    }

    public Optional<Player> getPlayerStats(Sport sport, String playerId) {
        String key = statsKey(sport, playerId);
        return Optional.ofNullable(idToPlayer.get(key));
    }

    // Saves a Player object to the cache, associating it with both the query name and the player's actual name for future lookups, and persists the updated cache to disk
    public void savePlayer(Sport sport, String queryName, Player player) throws IOException {
        Files.createDirectories(cacheDir); // Ensures that the cache directory exists before attempting to write to the cache files, preventing potential errors if the directory is missing
        nameToId.put(nameKey(sport, queryName), player.getId());
        nameToId.put(nameKey(sport, player.getName()), player.getId());
        idToPlayer.put(statsKey(sport, player.getId()), player);
        mapper.writeValue(idCacheFile.toFile(), nameToId);
        mapper.writeValue(statsCacheFile.toFile(), idToPlayer);
    }

    private String nameKey(Sport sport, String name) {
        return sport.name() + ":" + name.trim().toLowerCase();
    }

    private String statsKey(Sport sport, String playerId) {
        return sport.name() + ":" + playerId.trim();
    }
}