package com.BookReviewSystem.BookReviewSystem.Repository;

import com.BookReviewSystem.BookReviewSystem.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByEmail(String email);

    List<User> findByLocation_Province(String province);

    List<User> findByLocation_ProvinceCode(String provinceCode);

    List<User> findByLocation_District(String district);

    List<User> findByLocation_Sector(String sector);

    List<User> findByLocation_Village(String village);
}