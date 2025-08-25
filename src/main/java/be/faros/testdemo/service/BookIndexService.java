package be.faros.testdemo.service;

import be.faros.testdemo.service.dto.BookDTO;

import java.util.List;

public interface BookIndexService {
    List<BookDTO> searchBooks(String keyword);

    BookDTO getBookByISBN(String isbn);
}
