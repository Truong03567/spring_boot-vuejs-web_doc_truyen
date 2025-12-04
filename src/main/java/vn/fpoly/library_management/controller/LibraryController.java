package vn.fpoly.library_management.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.fpoly.library_management.dto.Book.BookRequest;
import vn.fpoly.library_management.dto.Book.BookResponse;
import vn.fpoly.library_management.service.BookService;


import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class LibraryController {

    private final BookService bookService;

    @GetMapping
    public ResponseEntity<List<BookResponse>> getAllBooks() {
        List<BookResponse> books = bookService.findAllBooks();

        return new ResponseEntity<>(books , HttpStatus.OK);
    }

    @GetMapping("{id}")
    public ResponseEntity<BookResponse> getBookById(@Valid @PathVariable Long id) {

        return new ResponseEntity<>(bookService.findBookById(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<BookResponse> addBook(@Valid @RequestBody BookRequest bookRequest) {
        return new ResponseEntity<>(bookService.createBook(bookRequest), HttpStatus.CREATED);
    }

    @PutMapping("{id}")
    public ResponseEntity<BookResponse> updateBook(@Valid @PathVariable long id , @RequestBody BookRequest bookRequest) {
        return new ResponseEntity<>(bookService.updateBook(bookRequest , id), HttpStatus.OK);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<BookResponse> deleteBook(@PathVariable long id) {
        bookService.DeleteBook(id);

        return ResponseEntity.noContent().build();
    }
}
