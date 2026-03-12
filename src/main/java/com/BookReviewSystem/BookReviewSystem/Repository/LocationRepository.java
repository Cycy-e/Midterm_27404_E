package com.BookReviewSystem.BookReviewSystem.Repository;

import com.BookReviewSystem.BookReviewSystem.Entity.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LocationRepository extends JpaRepository<Location, Long> {

    List<Location> findByProvince(String province);

    List<Location> findByProvinceCode(String provinceCode);

    List<Location> findByDistrict(String district);

    List<Location> findBySector(String sector);

    List<Location> findByVillage(String village);
}