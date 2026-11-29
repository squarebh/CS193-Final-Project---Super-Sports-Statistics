import java.io.IOException;
import java.util.Map;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to Super Sports Statistics!");

        EspnClient client = new EspnClient();
        String query = "LeBron James";
        try {
            Optional<Player> result = client.searchPlayer(query, Sport.NBA);
            if (result.isEmpty()) {
                System.out.println("Player not found: " + query);
                return;
            }
            Player player = result.get();
            System.out.println(player.getName() + " (#" + player.getJersey() + ", "
                    + player.getPosition() + ") - " + player.getTeam());
            System.out.println("Stats (" + player.getSeasonLabel() + "):");

            // Iterates over the player's stats and prints each stat label and value in a formatted manner
            for (Map.Entry<String, String> entry : player.getStats().entrySet()) {
                System.out.println("  " + entry.getKey() + ": " + entry.getValue());
            }
        } catch (IOException e) {
            System.err.println("Network/API error: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Request interrupted: " + e.getMessage());
        }
    }
}