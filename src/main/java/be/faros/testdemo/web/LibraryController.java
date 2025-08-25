package be.faros.testdemo.web;

import be.faros.testdemo.service.LibraryService;
import be.faros.testdemo.service.dto.BookDTO;
import be.faros.testdemo.service.dto.LibraryDTO;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/libraries")
@PreAuthorize("isAuthenticated()")
public class LibraryController {
    private final LibraryService libraryService;

    public LibraryController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @GetMapping
    public @ResponseBody List<LibraryDTO> getLibraries() {
        return libraryService.getLibraries();
    }

    @GetMapping("/{id}")
    public @ResponseBody LibraryDTO getLibrary(@PathVariable UUID id) {
        return libraryService.getLibrary(id);
    }

    @PostMapping("/{id}/books")
    public @ResponseBody BookDTO addBookToLibrary(@PathVariable UUID id, @RequestBody String isbn) {
        return libraryService.addBookToLibrary(id, isbn);
    }
}
