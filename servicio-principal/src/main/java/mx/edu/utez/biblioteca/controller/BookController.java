package mx.edu.utez.biblioteca.controller;

import jakarta.validation.Valid;
import mx.edu.utez.biblioteca.dto.libro.BookRequest;
import mx.edu.utez.biblioteca.dto.libro.BookResponse;
import mx.edu.utez.biblioteca.model.Book;
import mx.edu.utez.biblioteca.service.BookService;
import mx.edu.utez.biblioteca.service.AuthorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final AuthorService authorService;

    public BookController(
            BookService bookService,
            AuthorService authorService) {
        this.bookService = bookService;
        this.authorService = authorService;
    }

    @PostMapping
    public ResponseEntity<BookResponse> register(@Valid @RequestBody BookRequest dto) {

        Book newBook = bookService.register(toBookEntity(dto));

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(toBookResponse(newBook));
    }

    @GetMapping
    public ResponseEntity<List<BookResponse>> findAll() {

        List<BookResponse> dto = bookService.findAllService()
                .stream()
                .map(this::toBookResponse)
                .toList();

        return ResponseEntity.ok(dto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookResponse> findById(
            @PathVariable Long id) {

        Book book = bookService.findByIdService(id);

        return ResponseEntity.ok(toBookResponse(book));
    }

    private BookResponse toBookResponse(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getSection(),
                book.getYearPublication(),
                book.getAuthor().getId(),
                book.getAuthor().getName(),
                bookService.getFinePerDay(book));
    }

    private Book toBookEntity(BookRequest request) {

        Book book = new Book();
        book.setTitle(request.title());
        book.setSection(request.section());
        book.setYearPublication(request.yearPublication());
        book.setAuthor(authorService.consultById(request.authorId()));

        return book;
    }

}
