package be.faros.testdemo.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class BookClient {
    private final RestClient restClient;

    public BookClient(RestClient.Builder builder) {
        this.restClient = builder
                .build();
    }

    public Book getBook(String isbn) {
        return restClient
                .get()
                .uri("/books/{isbn}", isbn)
                .retrieve()
                .body(Book.class);
    }
}
