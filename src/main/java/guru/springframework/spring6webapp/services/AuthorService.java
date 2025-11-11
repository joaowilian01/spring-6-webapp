package guru.springframework.spring6webapp.services;

import guru.springframework.spring6webapp.domain.Author;

/**
 * Criado por, João Wilian
 * Data: 10/11/2025
 */
public interface AuthorService {

    Iterable<Author> findAll();
}
