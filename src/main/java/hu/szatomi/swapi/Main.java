package hu.szatomi.swapi;

import java.io.IOException;
import java.io.PrintStream;
import java.io.StringReader;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.List;
import javax.json.Json;
import javax.json.JsonObject;
import javax.json.JsonReader;

public class Main {
    private static final String FILMS_URL = "https://swapi.info/api/films";

    public static void main(String[] args) throws IOException, InterruptedException {
        PrintStream out = new PrintStream(System.out, true, StandardCharsets.UTF_8);

        String json = download(FILMS_URL);
        List<Film> films = parse(json);

        out.println("JSON:");
        out.println(json);
        out.println();
        out.println("Star Wars filmek:");
        out.println();
        films.forEach(film -> out.println(film.pretty()));
    }

    private static String download(String url) throws IOException, InterruptedException {
        try (HttpClient client = HttpClient.newHttpClient()) {
            HttpRequest request = HttpRequest.newBuilder(URI.create(url)).GET().build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                throw new IOException("HTTP hiba: " + response.statusCode());
            }

            return response.body();
        }
    }

    private static List<Film> parse(String json) {
        try (JsonReader reader = Json.createReader(new StringReader(json))) {
            return reader.readArray()
                    .getValuesAs(JsonObject.class)
                    .stream()
                    .map(Film::fromJson)
                    .toList();
        }
    }
}
