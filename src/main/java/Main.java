import java.io.IOException;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("   Welcome to Super Sports Statistics!   ");

        EspnClient client = new EspnClient();
        try (Scanner scanner = new Scanner(System.in)) {
            boolean keepRunning = true;
            while (keepRunning) {
                Optional<Sport> selectedSport = promptSport(scanner);
                if (selectedSport.isEmpty()) {
                    break; // Stop if user chose Exit
                }
                String playerName = promptPlayerName(scanner);
                searchAndDisplay(client, selectedSport.get(), playerName);
                keepRunning = promptContinue(scanner);
            }
        }
        System.out.println("Thanks for using Super Sports Statistics. Goodbye!");
    }

    // Prompts the user for a sport selection, returning an Optional containing the selected Sport or empty if the user chooses to exit
    private static Optional<Sport> promptSport(Scanner scanner) {
        while (true) {
            System.out.println("\nSelect a sport:");
            System.out.println("  1) NBA");
            System.out.println("  2) NFL");
            System.out.println("  3) MLB");
            System.out.println("  0) Exit");
            System.out.print("> ");
            String input = scanner.nextLine().trim().toUpperCase();
            switch (input) {
                case "1", "NBA":
                    return Optional.of(Sport.NBA);
                case "2", "NFL":
                    return Optional.of(Sport.NFL);
                case "3", "MLB":
                    return Optional.of(Sport.MLB);
                case "0", "EXIT", "QUIT", "Q":
                    return Optional.empty();
                default:
                    System.out.println("Invalid choice. Please enter 1 (NBA), 2 (NFL), 3 (MLB), or 0 (Exit).");
            }
        }
    }

    // Prompts the user for a player name, ensuring that the input is not blank, and returns the trimmed player name
    private static String promptPlayerName(Scanner scanner) {
        while (true) {
            System.out.print("Enter player name: ");
            String name = scanner.nextLine().trim();
            if (!name.isBlank()) {
                return name;
            }
            System.out.println("Player name cannot be empty. Please try again.");
        }
    }

    // Searches for a player by name and sport, printing the player's details and stats if found, or an error message if not found
    private static void searchAndDisplay(EspnClient client, Sport sport, String playerName) {
        System.out.println("Searching " + sport + " for \"" + playerName + "\"...");
        try {
            Optional<Player> result = client.searchPlayer(playerName, sport);
            if (result.isEmpty()) {
                System.out.println("Player not found: \"" + playerName + "\" in " + sport + ".");
                return;
            }
            printPlayer(result.get());
        } catch (IOException e) {
            System.out.println("Network/API error: Could not reach ESPN (" + e.getMessage() + ").");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Request was interrupted: Please try again.");
        }
    }

    // Prints the player's details and stats in a readable format, including name, jersey number, position, team, and season stats
    private static void printPlayer(Player player) {
        System.out.println("\n----------------------------------------");
        System.out.println(player.getName() + " (#" + player.getJersey() + ", "
                + player.getPosition() + ") - " + player.getTeam());
        System.out.println("Stats (" + player.getSeasonLabel());
        System.out.println("----------------------------------------");
        if (player.getStats().isEmpty()) {
            System.out.println("  No current season stats available.");
            return;
        }
        // Print each stat in the order they were added to the LinkedHashMap
        for (Map.Entry<String, String> entry : player.getStats().entrySet()) {
            System.out.printf("  %-12s %s%n", entry.getKey() + ": ", entry.getValue());
        }
    }

    // Prompts the user to continue searching for another player or exit, returning true if the user wants to continue, or false if they want to exit
    private static boolean promptContinue(Scanner scanner) {
        while (true) {
            System.out.print("\nSearch another player? (y/n): ");
            String answer = scanner.nextLine().trim().toLowerCase();
            if (answer.equals("y") || answer.equals("yes")) {
                return true;
            }
            if (answer.equals("n") || answer.equals("no")) {
                return false;
            }
            System.out.println("Please enter 'y' or 'n'.");
        }
    }
}