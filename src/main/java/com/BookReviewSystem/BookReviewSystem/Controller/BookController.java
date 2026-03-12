package com.BookReviewSystem.BookReviewSystem.Controller;

import com.BookReviewSystem.BookReviewSystem.Entity.Book;
import com.BookReviewSystem.BookReviewSystem.Service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public ResponseEntity<Book> createBook(@RequestBody Book book) {
        return ResponseEntity.ok(bookService.saveBook(book));
    }

    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    @PostMapping("/{bookId}/tags")
    public ResponseEntity<Book> assignTags(
            @PathVariable Long bookId,
            @RequestParam List<Long> tagIds) {
        return ResponseEntity.ok(
            bookService.addTagsToBook(bookId, tagIds));
    }
}