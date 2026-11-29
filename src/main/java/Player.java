import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class Player {
    private final String id;
    private final String name;
    private final Sport sport;
    private final String team;
    private final String position;
    private final String jersey;
    private final String seasonLabel;
    private final Map<String, String> stats; // Using LinkedHashMap to maintain insertion order of stats

    public Player(@JsonProperty("id") String id, @JsonProperty("name") String name, @JsonProperty("sport") Sport sport, @JsonProperty("team") String team,
            @JsonProperty("position") String position, @JsonProperty("jersey") String jersey, @JsonProperty("seasonLabel") String seasonLabel,
            @JsonProperty("stats") Map<String, String> stats) {
        this.id = id;
        this.name = name;
        this.sport = sport;
        this.team = team;
        this.position = position;
        this.jersey = jersey;
        this.seasonLabel = seasonLabel;
        this.stats = new LinkedHashMap<>(stats);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Sport getSport() {
        return sport;
    }

    public String getTeam() {
        return team;
    }

    public String getPosition() {
        return position;
    }

    public String getJersey() {
        return jersey;
    }

    public String getSeasonLabel() {
        return seasonLabel;
    }

    public Map<String, String> getStats() {
        return Collections.unmodifiableMap(stats);
    }
}