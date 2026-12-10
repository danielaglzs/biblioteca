package mx.edu.utez.biblioteca.service;

import mx.edu.utez.biblioteca.exception.ResourceNotFoundException;
import mx.edu.utez.biblioteca.model.Author;
import mx.edu.utez.biblioteca.repository.AuthorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    public Author register(Author author) {
        return authorRepository.save(author);
    }

    public List<Author> consultAll() {
        return authorRepository.findAll();
    }

    public Author consultById(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Autor no encontrado"));
    }

}