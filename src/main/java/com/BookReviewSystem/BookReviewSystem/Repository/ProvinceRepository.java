package com.BookReviewSystem.BookReviewSystem.Repository;

import com.BookReviewSystem.BookReviewSystem.Entity.Province;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProvinceRepository extends JpaRepository<Province, Long> {
}