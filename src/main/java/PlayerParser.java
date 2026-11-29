import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;

public class PlayerParser {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    // Parses a JSON InputStream into a Player object, given the sport context
    public static Player parse(InputStream jsonStream, Sport sport) throws IOException {
        JsonNode root = MAPPER.readTree(jsonStream);
        return fromJsonNode(root, sport);
    }
    
    // Parses a JSON string into a Player object, given the sport context
    public static Player parse(String json, Sport sport) throws IOException {
        JsonNode root = MAPPER.readTree(json);
        return fromJsonNode(root, sport);
    }

    // Converts a JsonNode representing the root of the JSON structure into a Player object to encapsulate the athlete's data
    private static Player fromJsonNode(JsonNode root, Sport sport) {
        JsonNode athlete = root.path("athlete");
        String id = athlete.path("id").asText("");
        String name = athlete.path("displayName").asText("Unknown");
        String team = athlete.path("team").path("displayName").asText("Free Agent");
        String position = athlete.path("position").path("abbreviation").asText("N/A");
        String jersey = athlete.path("jersey").asText("N/A");
        JsonNode statsSummary = athlete.path("statsSummary");
        String seasonLabel = statsSummary.path("displayName").asText("Current Season");
        Map<String, String> stats = new LinkedHashMap<>();
        JsonNode statistics = statsSummary.path("statistics");
        if (statistics.isArray()) { // Ensures that the statistics node is an array before iterating
            for (JsonNode statNode : statistics) {
                String label = statNode.path("abbreviation").asText("");
                if (label.isBlank()) { // Fallback to displayName if abbreviation is missing or blank
                    label = statNode.path("displayName").asText("");
                }
                String value = statNode.path("displayValue").asText("");
                if (!label.isBlank() && !value.isBlank()) { // Only add to stats if both label and value are non-blank
                    stats.put(label, value);
                }
            }
        }
        return new Player(id, name, sport, team, position, jersey, seasonLabel, stats);
    }
}