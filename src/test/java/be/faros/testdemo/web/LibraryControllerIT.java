package be.faros.testdemo.web;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.web.client.RestClientBuilderConfigurer;
import org.springframework.boot.test.autoconfigure.web.client.AutoConfigureMockRestServiceServer;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.web.client.MockServerRestClientCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.test.web.client.response.MockRestResponseCreators;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.client.RestClient;

import static org.awaitility.Awaitility.given;
import static org.springframework.http.HttpMethod.GET;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@AutoConfigureMockRestServiceServer
class LibraryControllerIT {
    @Autowired
    private MockServerRestClientCustomizer mockServerRestClientCustomizer;
    @Autowired
    private RestClient.Builder bookIndexRestClientBuilder;

    @Autowired
    private MockMvc mockMvc;

    @Test
    @WithMockUser
    @Sql(statements = "INSERT INTO LIBRARY(ID, NAME) VALUES ('01969175-ebb8-7fad-b229-0e4d1364ff04', 'Test library name')")
    void testAddBookToLibrary() throws Exception {
        MockRestServiceServer mockServer = mockServerRestClientCustomizer.getServer(bookIndexRestClientBuilder);
        mockServer.expect(requestTo("http://localhost:20000/books/isbn"))
                .andExpect(method(GET))
                .andRespond(MockRestResponseCreators.withAccepted()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body("""
                                {
                                    "isbn": "isbn",
                                    "title": "a nice title",
                                    "author": "a bad test author"
                                }
                                """));

        mockMvc.perform(post("/libraries/01969175-ebb8-7fad-b229-0e4d1364ff04/books")
                        .content("isbn"))
                .andExpect(status().isOk())
                .andExpect(content().json("""
                        {
                          "isbn": "isbn",
                          "title": "a nice title",
                          "author": "a bad test author"
                        }
                        """));
    }

    @TestConfiguration
    public static class TestConfig {
        @Bean
        RestClient.Builder bookIndexRestClientBuilder(RestClientBuilderConfigurer configurer) {
            return configurer.configure(RestClient.builder());
        }
    }
}
