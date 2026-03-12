package com.BookReviewSystem.BookReviewSystem.Controller;

import com.BookReviewSystem.BookReviewSystem.Entity.Review;
import com.BookReviewSystem.BookReviewSystem.Service.ReviewService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @PostMapping
    public ResponseEntity<Review> addReview(
            @RequestBody Review review) {
        return ResponseEntity.ok(reviewService.saveReview(review));
    }

    @GetMapping("/book/{bookId}")
    public ResponseEntity<Page<Review>> getReviews(
            @PathVariable Long bookId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "rating") String sortBy) {
        return ResponseEntity.ok(
            reviewService.getReviewsForBook(
                bookId, page, size, sortBy));
    }
}
