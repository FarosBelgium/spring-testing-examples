package be.faros.testdemo.service;

import be.faros.testdemo.client.bookindex.api.BookApi;
import be.faros.testdemo.client.bookindex.model.Book;
import be.faros.testdemo.service.dto.BookDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookIndexServiceImpl implements BookIndexService {
    private final BookApi bookApi;

    public BookIndexServiceImpl(BookApi bookApi) {
        this.bookApi = bookApi;
    }

    private static BookDTO map(Book book) {
        BookDTO bookDTO = new BookDTO();
        bookDTO.setIsbn(book.getIsbn());
        bookDTO.setTitle(book.getTitle());
        bookDTO.setAuthor(book.getAuthor());
        return bookDTO;
    }

    @Override
    public List<BookDTO> searchBooks(String keyword) {
        List<Book> books = bookApi.getBooks(keyword);
        return books.stream().map(BookIndexServiceImpl::map).toList();
    }

    @Override
    public BookDTO getBookByISBN(String isbn) {
        Book book = bookApi.getBookByISBN(isbn);
        return map(book);
    }
}
