package be.faros.testdemo.config;

import be.faros.testdemo.client.bookindex.ApiClient;
import be.faros.testdemo.client.bookindex.api.BookApi;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class BookClientConfiguration {
    @Bean
    public BookApi bookApi(ApiClient apiClient) {
        return new BookApi(apiClient);
    }

    @Bean
    public ApiClient apiClient(RestClient.Builder bookIndexRestClientBuilder, @Value("${book-index.url}") String bookIndexUrl) {
        return new ApiClient(bookIndexRestClientBuilder.baseUrl(bookIndexUrl).build());
    }
}
