import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Optional;

public class EspnClient {
    // Base URL templates for ESPN API endpoints, with placeholders for dynamic values, allowing for flexible construction of search and athlete URLs based on sport and player information
    private static final String SEARCH_URL = "https://site.web.api.espn.com/apis/common/v3/search?query=%s&limit=5&type=player&sport=%s&league=%s";
    private static final String ATHLETE_URL = "https://site.web.api.espn.com/apis/common/v3/sports/%s/%s/athletes/%s";
    private final HttpClient httpClient;
    private final ObjectMapper mapper;

    // Initializes the ESPN client with a configured HTTP client and JSON object mapper for making requests and parsing responses
    public EspnClient() {
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();
        this.mapper = new ObjectMapper();
    }

    // Searches for a player's ID by name and sport, returning an Optional containing the ID if found, or empty if not found
    public Optional<String> searchPlayerId(String playerName, Sport sport)
            throws IOException, InterruptedException {
        String encodedName = URLEncoder.encode(playerName.trim(), StandardCharsets.UTF_8); // URL-encodes the player name to ensure it is safe for inclusion in the query string
        String url = String.format(SEARCH_URL, encodedName, sport.getSportPath(), sport.getLeaguePath()); // Constructs the search URL by replacing placeholders with the encoded player name and sport/league paths
        String json = sendGet(url);
        JsonNode root = mapper.readTree(json);
        JsonNode items = root.path("items");
        if (items.isArray() && !items.isEmpty()) {
            // Prefer a result whose league explicitly matches the requested sport
            for (JsonNode item : items) {
                String league = item.path("league").asText("");
                String id = item.path("id").asText("");
                if (!id.isBlank() && league.equalsIgnoreCase(sport.getLeaguePath())) {
                    return Optional.of(id);
                }
            }
            // Fallback to the first result if league metadata wasn't included
            String firstId = items.get(0).path("id").asText(""); // Extracts the ID of the first search result, ensuring that it is not blank before returning it as an Optional
            if (!firstId.isBlank()) {
                return Optional.of(firstId);
            }
        }
        return Optional.empty();
    }

    public Player fetchPlayerStats(String playerId, Sport sport)
            throws IOException, InterruptedException {
        String url = String.format(ATHLETE_URL, sport.getSportPath(), sport.getLeaguePath(), playerId);
        String json = sendGet(url);
        return PlayerParser.parse(json, sport);
    }

    // Searches for a player by name and sport, returning an Optional containing the Player object if found, or empty if not found
    public Optional<Player> searchPlayer(String playerName, Sport sport)
            throws IOException, InterruptedException {
        Optional<String> id = searchPlayerId(playerName, sport);
        if (id.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(fetchPlayerStats(id.get(), sport));
    }

    // Centralizes the HttpClient call and error handling for GET requests, returning the response body as a string
    private String sendGet(String url) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .timeout(Duration.ofSeconds(10))
                .header("Accept", "application/json")
                .GET()
                .build();
        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() != 200) {
            throw new IOException("ESPN API returned HTTP " + response.statusCode() + " for " + url);
        }
        return response.body();
    }
}