package be.faros.testdemo.web;

import be.faros.testdemo.service.BookIndexService;
import be.faros.testdemo.service.dto.BookDTO;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/books")
@PreAuthorize("isAuthenticated()")
public class BookIndexController {
    private final BookIndexService bookIndexService;

    public BookIndexController(BookIndexService bookIndexService) {
        this.bookIndexService = bookIndexService;
    }

    @GetMapping
    public @ResponseBody List<BookDTO> getBooks(@RequestParam(required = false) String keyword) {
        return bookIndexService.searchBooks(keyword);
    }

    @GetMapping("/{isbn}")
    public @ResponseBody BookDTO getBook(@PathVariable String isbn) {
        return bookIndexService.getBookByISBN(isbn);
    }
}
