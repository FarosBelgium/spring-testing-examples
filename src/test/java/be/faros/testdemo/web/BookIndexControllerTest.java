package be.faros.testdemo.web;

import be.faros.testdemo.service.BookIndexService;
import be.faros.testdemo.service.dto.BookDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.convention.TestBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BookIndexController.class)
public class BookIndexControllerTest {
    @Autowired
    private MockMvc mvc;

    @TestBean
    private BookIndexService bookIndexService;

    /**
     * Stubbed bookIndexService
     **/
    static BookIndexService bookIndexService() {
        return new BookIndexService() {
            @Override
            public List<BookDTO> searchBooks(String keyword) {
                BookDTO bookDTO = new BookDTO();
                bookDTO.setTitle("contains the keyword");
                bookDTO.setAuthor("author");
                bookDTO.setIsbn("a unique isbn");
                return List.of(bookDTO);
            }

            @Override
            public BookDTO getBookByISBN(String isbn) {
                BookDTO bookDTO = new BookDTO();
                bookDTO.setTitle("a random title");
                bookDTO.setAuthor("author");
                bookDTO.setIsbn(isbn);
                return bookDTO;
            }
        };
    }

    @Test
    @WithMockUser
    void getBooks() throws Exception {
        mvc.perform(get("/books"))
                .andExpect(status().isOk())
                .andExpect(content().json("""
                        [{
                        "id": null,
                        "title": "contains the keyword",
                        "author": "author",
                        "isbn": "a unique isbn"
                        }]
                        """));
    }

    @Test
    @WithMockUser
    void getBook() throws Exception {
        mvc.perform(get("/books/01969175-ebb8-7fad-b229-0e4d1364ff05"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().json("""
                        {
                        "id": null,
                        "title": "a random title",
                        "author": "author",
                        "isbn": "01969175-ebb8-7fad-b229-0e4d1364ff05"
                        }
                        """));
    }
}
