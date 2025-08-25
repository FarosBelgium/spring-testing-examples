package be.faros.testdemo.service.dto;

import java.util.List;
import java.util.UUID;

public class LibraryDTO {
    private UUID id;
    private String name;
    private List<BookDTO> books;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<BookDTO> getBooks() {
        return books;
    }

    public void setBooks(List<BookDTO> books) {
        this.books = books;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }
}
