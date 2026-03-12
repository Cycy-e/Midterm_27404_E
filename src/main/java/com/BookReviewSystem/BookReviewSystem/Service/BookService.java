package com.BookReviewSystem.BookReviewSystem.Service;

import com.BookReviewSystem.BookReviewSystem.Entity.Book;
import com.BookReviewSystem.BookReviewSystem.Entity.Tag;
import com.BookReviewSystem.BookReviewSystem.Repository.BookRepository;
import com.BookReviewSystem.BookReviewSystem.Repository.TagRepository;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final TagRepository tagRepository;

    public BookService(BookRepository bookRepository,
                       TagRepository tagRepository) {
        this.bookRepository = bookRepository;
        this.tagRepository = tagRepository;
    }

    public Book saveBook(Book book) {
        if (book.getTags() == null) {
            book.setTags(new ArrayList<>());
        }
        return bookRepository.save(book);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book addTagsToBook(Long bookId, List<Long> tagIds) {
        Book book = bookRepository.findById(bookId)
            .orElseThrow(() -> new RuntimeException(
                "Book not found with id: " + bookId));
        List<Tag> tags = tagRepository.findAllById(tagIds);
        book.setTags(tags);
        return bookRepository.save(book);
    }
}