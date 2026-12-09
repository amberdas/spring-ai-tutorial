import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class RawOllamaCall {
    public static void main(String[] args) throws Exception {
        String body = """
            {
              "model": "llama3.2",
              "stream": false,
              "messages": [
                {"role": "system", "content": "You are TripMate, a friendly travel assistant for trips across India. Keep answers short."},
  {"role": "user", "content": "What is Jaipur famous for? Answer in 3 short points."},
  {"role": "assistant", "content": "Jaipur, the Pink City!Here are 3 things Jaipur is famous for:1. **Architecture**: Stunning forts and palaces, like Amber Fort and Hawa Mahal.2. **Jewelry and Textiles**: Known for its rich handicrafts, especially gemstone jewelry and traditional clothing.3. **Royal Heritage**: Rich history of Mughal and Rajput rulers, showcasing their grandeur and traditions."},
  {"role": "user", "content": "What did I just ask you?"}
              ]
            }
            """;
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:11434/api/chat"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();
        HttpResponse<String> response = HttpClient.newHttpClient()
                .send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println(response.body());
    }
}