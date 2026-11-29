import java.io.IOException;
import java.util.Map;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to Super Sports Statistics!");

        EspnClient client = new EspnClient();
        searchAndPrint(client, Sport.NBA, "LeBron James");
        searchAndPrint(client, Sport.NFL, "Patrick Mahomes");
        searchAndPrint(client, Sport.MLB, "Aaron Judge");
    }

    // Searches for a player by name and sport, printing the player's details and stats if found, or an error message if not found
    private static void searchAndPrint(EspnClient client, Sport sport, String query) {
        System.out.println("\n--- Searching " + sport + ": " + query + " ---");
        try {
            Optional<Player> result = client.searchPlayer(query, sport);
            if (result.isEmpty()) {
                System.out.println("Player not found: " + query);
                return;
            }
            printPlayer(result.get());
        } catch (IOException e) {
            System.err.println("Network/API error: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Request interrupted: " + e.getMessage());
        }
    }

    // Prints the player's details and stats in a readable format, including name, jersey number, position, team, and season stats
    private static void printPlayer(Player player) {
        System.out.println(player.getName() + " (#" + player.getJersey() + ", "
                + player.getPosition() + ") - " + player.getTeam());
        System.out.println("Stats (" + player.getSeasonLabel() + "):");
        if (player.getStats().isEmpty()) {
            System.out.println("  No current season stats available.");
            return;
        }
        // Print each stat in the order they were added to the LinkedHashMap
        for (Map.Entry<String, String> entry : player.getStats().entrySet()) {
            System.out.println("  " + entry.getKey() + ": " + entry.getValue());
        }
    }
}