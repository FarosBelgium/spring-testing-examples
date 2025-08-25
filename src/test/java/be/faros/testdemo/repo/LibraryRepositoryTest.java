package be.faros.testdemo.repo;

import be.faros.testdemo.domain.Library;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class LibraryRepositoryTest {
    @Autowired
    private LibraryRepository libraryRepository;

    @Test
    void findByName_returnsEmptyOptional() {
        Optional<Library> result = libraryRepository.findByName("test-10");

        assertThat(result).isEmpty();
    }

    @Test
    @Sql
    void findByName_returnsLibrary() {
        Optional<Library> result = libraryRepository.findByName("test-10");

        assertThat(result).isNotEmpty().map(Library::getName).contains("test-10");
    }
}
