package guru.springframework.spring6webapp.repositories;

import guru.springframework.spring6webapp.domain.Book;
import org.springframework.data.repository.CrudRepository;

/**
 * Criado por, João Wilian
 * Data: 09/11/2025
 */
public interface BookRepository extends CrudRepository<Book, Long> {
}
