package be.faros.testdemo.service;

import be.faros.testdemo.domain.Book;
import be.faros.testdemo.domain.Library;
import be.faros.testdemo.repo.LibraryRepository;
import be.faros.testdemo.service.dto.BookDTO;
import be.faros.testdemo.service.dto.LibraryDTO;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class LibraryService {
    private final LibraryRepository repository;
    private final BookIndexService bookIndexService;

    public LibraryService(LibraryRepository repository, BookIndexService bookIndexService) {
        this.repository = repository;
        this.bookIndexService = bookIndexService;
    }

    private static LibraryDTO map(Library library) {
        LibraryDTO libraryDTO = new LibraryDTO();
        libraryDTO.setId(library.getId());
        libraryDTO.setName(library.getName());
        libraryDTO.setBooks(library.getBooks().stream().map(LibraryService::map).toList());
        return libraryDTO;
    }

    private static BookDTO map(Book book) {
        BookDTO bookDTO = new BookDTO();
        bookDTO.setId(book.getId());
        bookDTO.setIsbn(book.getIsbn());
        bookDTO.setTitle(book.getTitle());
        bookDTO.setAuthor(book.getAuthor());
        return bookDTO;
    }

    public BookDTO addBookToLibrary(UUID libraryId, String isbn) {
        Library library = getLibraryById(libraryId);
        BookDTO indexedBook = bookIndexService.getBookByISBN(isbn);
        Book book = new Book();
        book.setTitle(indexedBook.getTitle());
        book.setAuthor(indexedBook.getAuthor());
        book.setIsbn(indexedBook.getIsbn());

        library.addBook(book);
        book.setLibrary(library);

        repository.save(library);
        return map(book);
    }

    private Library getLibraryById(UUID id) {
        return repository.findById(id).orElseThrow(() -> new EntityNotFoundException("Library with id " + id + " not found"));
    }

    public LibraryDTO getLibrary(UUID id) {
        return map(getLibraryById(id));
    }

    public List<LibraryDTO> getLibraries() {
        return repository.findAll().stream().map(LibraryService::map).toList();
    }
}
