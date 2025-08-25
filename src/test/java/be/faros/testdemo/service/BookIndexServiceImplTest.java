package be.faros.testdemo.service;

import be.faros.testdemo.client.bookindex.api.BookApi;
import be.faros.testdemo.client.bookindex.model.Book;
import be.faros.testdemo.service.dto.BookDTO;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

@SpringBootTest
class BookIndexServiceImplTest {
    @MockitoBean
    private BookApi bookApi;

    @Autowired
    private BookIndexServiceImpl bookIndexService;

    @AfterEach
    void tearDown() {
        verifyNoMoreInteractions(bookApi);
    }

    @Test
    void searchBooks() {
        Book book = new Book();
        book.setTitle("Book Title");
        book.setAuthor("Author");
        book.setIsbn("ISBN");

        when(bookApi.getBooks("key")).thenReturn(List.of(book));

        List<BookDTO> result = bookIndexService.searchBooks("key");

        BookDTO expectedBook = new BookDTO();
        expectedBook.setTitle("Book Title");
        expectedBook.setAuthor("Author");
        expectedBook.setIsbn("ISBN");
        assertThat(result).usingRecursiveComparison().isEqualTo(List.of(expectedBook));

        verify(bookApi).getBooks("key");
    }

    @Test
    void getBookByISBN() {
        Book book = new Book();
        book.setTitle("Book Title");
        book.setAuthor("Author");
        book.setIsbn("ISBN");

        when(bookApi.getBookByISBN("ISBN")).thenReturn(book);

        BookDTO result = bookIndexService.getBookByISBN("ISBN");
        BookDTO expectedBook = new BookDTO();
        expectedBook.setTitle("Book Title");
        expectedBook.setAuthor("Author");
        expectedBook.setIsbn("ISBN");
        assertThat(result).usingRecursiveComparison().isEqualTo(expectedBook);

        verify(bookApi).getBookByISBN("ISBN");
    }
}