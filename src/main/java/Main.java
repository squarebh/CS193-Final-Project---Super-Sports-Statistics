import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to Super Sports Statistics!");

        // Hardcoded NBA athlete endpoint (Lebron James, ID 1966);
        String url = "https://site.web.api.espn.com/apis/common/v3/sports/basketball/nba/athletes/1966";
        HttpClient client = HttpClient.newBuilder() // created to manage connections and send requests
                .connectTimeout(Duration.ofSeconds(10)) // prevents app hanging forever if the server is unresponsive
                .build();
        HttpRequest request = HttpRequest.newBuilder() // created to define the request to be sent
                .uri(URI.create(url))
                .timeout(Duration.ofSeconds(10)) // request timeout to avoid hanging
                .header("Accept", "application/json") // specifies that we want the response in JSON format
                .GET()
                .build();
        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString()); // for sending the request as well as reading the response as a string
            System.out.println("Status Code: " + response.statusCode());
            System.out.println("Raw JSON:");
            System.out.println(response.body());
        } catch (IOException e) {
            System.err.println("Network error while contacting ESPN: " + e.getMessage()); // for catching connection failures, timeouts, etc
        } catch (InterruptedException e) { // for catching interruptions during the send() call
            Thread.currentThread().interrupt();
            System.err.println("Request was interrupted: " + e.getMessage());
        }
    }
}