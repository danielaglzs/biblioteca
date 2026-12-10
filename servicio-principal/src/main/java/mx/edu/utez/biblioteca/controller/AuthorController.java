package mx.edu.utez.biblioteca.controller;

import jakarta.validation.Valid;
import mx.edu.utez.biblioteca.dto.autor.AuthorRequest;
import mx.edu.utez.biblioteca.dto.autor.AuthorResponse;
import mx.edu.utez.biblioteca.dto.libro.BookResponse;
import mx.edu.utez.biblioteca.model.Author;
import mx.edu.utez.biblioteca.model.Book;
import mx.edu.utez.biblioteca.service.AuthorService;
import mx.edu.utez.biblioteca.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;
    private final BookService bookService;

    public AuthorController(AuthorService authorService, BookService bookService) {
        this.authorService = authorService;
        this.bookService = bookService;
    }

    @PostMapping
    public ResponseEntity<AuthorResponse> register(@Valid @RequestBody AuthorRequest dto) {

        Author newAuthor = authorService.register(toAuthorEntity(dto));

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(toAuthorResponse(newAuthor));
    }

    @GetMapping
    public ResponseEntity<List<AuthorResponse>> findAll() {

        List<AuthorResponse> response = authorService.consultAll()
                .stream()
                .map(this::toAuthorResponse)
                .toList();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}/books")
    public ResponseEntity<List<BookResponse>> findBooksByAuthor(
            @PathVariable Long id) {

        List<BookResponse> dto = bookService.findByAuthor(id)
                .stream()
                .map(this::toBookResponse)
                .toList();

        return ResponseEntity.ok(dto);
    }

    private Author toAuthorEntity(AuthorRequest dto) {

        Author author = new Author();
        author.setName(dto.name());
        author.setNacionality(dto.nacionality());

        return author;
    }

    private AuthorResponse toAuthorResponse(Author author) {

        return new AuthorResponse(
                author.getId(),
                author.getName(),
                author.getNacionality()
        );
    }

    private BookResponse toBookResponse(Book book) {

        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getSection(),
                book.getYearPublication(),
                book.getAuthor().getId(),
                book.getAuthor().getName(),
                bookService.getFinePerDay(book)
        );
    }



}