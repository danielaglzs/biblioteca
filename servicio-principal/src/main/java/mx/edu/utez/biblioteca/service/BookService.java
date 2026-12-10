package mx.edu.utez.biblioteca.service;

import mx.edu.utez.biblioteca.client.AuxClient;
import mx.edu.utez.biblioteca.exception.ResourceNotFoundException;
import mx.edu.utez.biblioteca.model.Book;
import mx.edu.utez.biblioteca.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.time.Year;
import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorService authorService;
    private final AuxClient auxClient;

    public BookService(
            BookRepository bookRepository,
            AuthorService authorService,
            AuxClient auxClient) {
        this.bookRepository = bookRepository;
        this.authorService = authorService;
        this.auxClient = auxClient;
    }

    public Book register(Book book) {

        int anioActual = Year.now().getValue();

        if (book.getYearPublication() > anioActual) {
            throw new IllegalArgumentException(
                    "El año de publicación no puede ser futuro.");
        }

        return bookRepository.save(book);
    }

    public List<Book> findAllService() {
        return bookRepository.findAll();
    }

    public Book findByIdService(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Libro no encontrado"));
    }

    public List<Book> findByAuthor(Long authorId) {
        authorService.consultById(authorId);

        return bookRepository.findByAuthorId(authorId);
    }

    public Integer getFinePerDay(Book book) {
        return auxClient.getFinePerDay(
                book.getSection().name()
        );
    }

}