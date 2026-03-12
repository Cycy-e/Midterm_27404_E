package com.BookReviewSystem.BookReviewSystem.Controller;

import com.BookReviewSystem.BookReviewSystem.Entity.User;
import com.BookReviewSystem.BookReviewSystem.Service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody User user) {
        try {
            return ResponseEntity.ok(userService.createUser(user));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/by-province/{name}")
    public ResponseEntity<List<User>> getByProvince(
            @PathVariable String name) {
        return ResponseEntity.ok(
            userService.getUsersByProvince(name));
    }

    @GetMapping("/by-province-code/{code}")
    public ResponseEntity<List<User>> getByProvinceCode(
            @PathVariable String code) {
        return ResponseEntity.ok(
            userService.getUsersByProvinceCode(code));
    }

    @GetMapping("/by-district/{name}")
    public ResponseEntity<List<User>> getByDistrict(
            @PathVariable String name) {
        return ResponseEntity.ok(
            userService.getUsersByDistrict(name));
    }

    @GetMapping("/by-sector/{name}")
    public ResponseEntity<List<User>> getBySector(
            @PathVariable String name) {
        return ResponseEntity.ok(
            userService.getUsersBySector(name));
    }

    @GetMapping("/by-village/{name}")
    public ResponseEntity<List<User>> getByVillage(
            @PathVariable String name) {
        return ResponseEntity.ok(
            userService.getUsersByVillage(name));
    }
}
