package com.BookReviewSystem.BookReviewSystem.Service;

import com.BookReviewSystem.BookReviewSystem.Entity.Review;
import com.BookReviewSystem.BookReviewSystem.Repository.ReviewRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;

    public ReviewService(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    public Review saveReview(Review review) {
        return reviewRepository.save(review);
    }

    public Page<Review> getReviewsForBook(Long bookId, int page,
                                          int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size,
                            Sort.by(sortBy).descending());
        return reviewRepository.findByBookId(bookId, pageable);
    }
}