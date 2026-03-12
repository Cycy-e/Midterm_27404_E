package com.BookReviewSystem.BookReviewSystem.Repository;

import com.BookReviewSystem.BookReviewSystem.Entity.Tag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TagRepository extends JpaRepository<Tag, Long> {
}