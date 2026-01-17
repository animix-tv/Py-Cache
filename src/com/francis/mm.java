import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;


void main() {
    HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("http://localhost:4444/filter?keyword=dragon%20ball&page="))
            .header("Accept", "*/*")
            .header("User-Agent", "Thunder Client (https://www.thunderclient.com)")
            .method("GET", HttpRequest.BodyPublishers.noBody())
            .build();
    HttpResponse<String> response = HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());
    System.out.println(response.body());
}
