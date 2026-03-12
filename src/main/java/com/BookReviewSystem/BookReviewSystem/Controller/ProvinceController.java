package com.BookReviewSystem.BookReviewSystem.Controller;

import com.BookReviewSystem.BookReviewSystem.Entity.Province;
import com.BookReviewSystem.BookReviewSystem.Repository.ProvinceRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/provinces")
public class ProvinceController {

    private final ProvinceRepository provinceRepository;

    public ProvinceController(ProvinceRepository provinceRepository) {
        this.provinceRepository = provinceRepository;
    }

    @PostMapping
    public ResponseEntity<Province> createProvince(
            @RequestBody Province province) {
        return ResponseEntity.ok(provinceRepository.save(province));
    }

    @GetMapping
    public ResponseEntity<List<Province>> getAllProvinces() {
        return ResponseEntity.ok(provinceRepository.findAll());
    }
}