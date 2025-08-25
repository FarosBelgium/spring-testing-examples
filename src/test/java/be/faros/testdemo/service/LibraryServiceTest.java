package be.faros.testdemo.service;

import be.faros.testdemo.domain.Book;
import be.faros.testdemo.domain.Library;
import be.faros.testdemo.repo.LibraryRepository;
import be.faros.testdemo.service.dto.BookDTO;
import be.faros.testdemo.service.dto.LibraryDTO;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LibraryServiceTest {
    @Mock
    private LibraryRepository libraryRepository;
    @Mock
    private BookIndexService bookIndexService;
    @InjectMocks
    private LibraryService libraryService;

    @AfterEach
    void tearDown() {
        verifyNoMoreInteractions(libraryRepository, bookIndexService);
    }

    @Test
    void getLibraryById_returnsLibrary() {
        UUID uuid = UUID.randomUUID();

        Library library = new Library();
        library.setName("Test Library");
        Book book = new Book();
        book.setLibrary(library);
        book.setIsbn("an isbn");
        book.setTitle("Test Title");
        book.setAuthor("Test Author");
        library.addBook(book);

        when(libraryRepository.findById(uuid)).thenReturn(Optional.of(library));

        LibraryDTO result = libraryService.getLibrary(uuid);

        LibraryDTO expected = new LibraryDTO();
        expected.setId(null);
        expected.setName("Test Library");
        BookDTO expectedBook = new BookDTO();
        expectedBook.setId(null);
        expectedBook.setIsbn("an isbn");
        expectedBook.setTitle("Test Title");
        expectedBook.setAuthor("Test Author");

        expected.setBooks(List.of(expectedBook));

        assertThat(result).usingRecursiveComparison().isEqualTo(expected);
    }

    @Test
    void getLibraryById_throwsEntityNotFoundException() {
        UUID uuid = UUID.fromString("01969155-b7c8-70e1-89db-06a837ff40b6");

        when(libraryRepository.findById(uuid)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> libraryService.getLibrary(uuid)).isInstanceOf(EntityNotFoundException.class).hasMessage("Library with id 01969155-b7c8-70e1-89db-06a837ff40b6 not found");
    }

    @Test
    void getLibraries_returnsLibraries() {
        Library library1 = new Library();
        library1.setName("Test Library");
        Book book1 = new Book();
        book1.setLibrary(library1);
        book1.setIsbn("an isbn");
        book1.setTitle("Test Title");
        book1.setAuthor("Test Author");
        library1.addBook(book1);

        Library library2 = new Library();
        library2.setName("Test Library");
        Book book2 = new Book();
        book2.setLibrary(library2);
        book2.setIsbn("an isbn");
        book2.setTitle("Test Title");
        book2.setAuthor("Test Author");
        library2.addBook(book2);

        when(libraryRepository.findAll()).thenReturn(List.of(library1, library2));

        List<LibraryDTO> result = libraryService.getLibraries();

        LibraryDTO expected1 = new LibraryDTO();
        expected1.setName("Test Library");
        BookDTO expectedBook1 = new BookDTO();
        expectedBook1.setIsbn("an isbn");
        expectedBook1.setTitle("Test Title");
        expectedBook1.setAuthor("Test Author");
        expected1.setBooks(Collections.singletonList(expectedBook1));

        LibraryDTO expected2 = new LibraryDTO();
        expected2.setName("Test Library");
        BookDTO expectedBook2 = new BookDTO();
        expectedBook2.setIsbn("an isbn");
        expectedBook2.setTitle("Test Title");
        expectedBook2.setAuthor("Test Author");
        expected2.setBooks(Collections.singletonList(expectedBook2));

        assertThat(result).usingRecursiveComparison().isEqualTo(List.of(expected1, expected2));
    }

    @Test
    void addBookToLibrary_throwsEntityNotFoundException() {
        UUID uuid = UUID.fromString("01969155-b7c8-70e1-89db-06a837ff40b6");
        String isbn = "an isbn";

        when(libraryRepository.findById(uuid)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> libraryService.addBookToLibrary(uuid, isbn)).isInstanceOf(EntityNotFoundException.class).hasMessage("Library with id 01969155-b7c8-70e1-89db-06a837ff40b6 not found");
    }

    @Test
    void addBookToLibrary_returnsBook() {
        UUID uuid = UUID.fromString("01969155-b7c8-70e1-89db-06a837ff40b6");
        String isbn = "an isbn";

        Library library = new Library();
        library.setName("Test Library");
        Book book = new Book();
        book.setLibrary(library);
        book.setIsbn("another isbn");
        book.setTitle("Test Title");
        book.setAuthor("Test Author");
        library.addBook(book);

        BookDTO bookDTO = new BookDTO();
        bookDTO.setIsbn(isbn);
        bookDTO.setTitle("indexed book title");
        bookDTO.setAuthor("indexed book author");

        when(libraryRepository.findById(uuid)).thenReturn(Optional.of(library));
        when(bookIndexService.getBookByISBN(isbn)).thenReturn(bookDTO);
        when(libraryRepository.save(library)).thenReturn(library);

        BookDTO result = libraryService.addBookToLibrary(uuid, isbn);

        assertThat(result).usingRecursiveComparison().isEqualTo(bookDTO);
    }
}
