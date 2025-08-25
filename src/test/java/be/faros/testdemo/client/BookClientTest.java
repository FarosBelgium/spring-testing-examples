package be.faros.testdemo.client;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.client.RestClientTest;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withStatus;

@RestClientTest(BookClient.class)
class BookClientTest {

    @Autowired
    private BookClient bookClient;

    @Autowired
    private MockRestServiceServer mockServer;

    @Test
    void getBook() {
        mockServer.expect(requestTo("/books/01969175-ebb8-7fad-b229-0e4d1364ff06"))
                .andExpect(method(HttpMethod.GET))
                .andRespond(withStatus(HttpStatus.OK)
                        .contentType(MediaType.APPLICATION_JSON)
                        .body("""
                        {
                            "isbn": "01969175-ebb8-7fad-b229-0e4d1364ff06",
                            "author": "a bad test author",
                            "title": "a fantastic book on testing"
                        }
                        """));

        Book book = bookClient.getBook("01969175-ebb8-7fad-b229-0e4d1364ff06");


        Book expectedBook = new Book();
        expectedBook.setIsbn("01969175-ebb8-7fad-b229-0e4d1364ff06");
        expectedBook.setAuthor("a bad test author");
        expectedBook.setTitle("a fantastic book on testing");

        assertThat(book).usingRecursiveComparison().isEqualTo(expectedBook);
    }
}