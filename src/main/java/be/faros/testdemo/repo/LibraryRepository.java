package be.faros.testdemo.repo;

import be.faros.testdemo.domain.Library;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.ListCrudRepository;

import java.util.Optional;
import java.util.UUID;

public interface LibraryRepository extends ListCrudRepository<Library, UUID> {
    Optional<Library> findByName(String name);
}
