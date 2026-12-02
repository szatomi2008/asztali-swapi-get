package hu.szatomi.swapi;

import javax.json.JsonObject;

public record Film(int episode, String title, String director, String producer, String releaseDate, String openingCrawl) {
    public static Film fromJson(JsonObject json) {
        return new Film(
                json.getInt("episode_id"),
                json.getString("title"),
                json.getString("director"),
                json.getString("producer"),
                json.getString("release_date"),
                json.getString("opening_crawl")
        );
    }

    public String pretty() {
        return """
                Episode %d: %s
                    Rendező:     %s
                    Producer:    %s
                    Megjelenés:  %s
                    Bevezető:
                %s
                """.formatted(episode, title, director, producer, releaseDate,
                openingCrawl.replace("\r", "").indent(8).stripTrailing());
    }
}
