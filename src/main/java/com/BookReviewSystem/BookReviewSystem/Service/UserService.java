package com.BookReviewSystem.BookReviewSystem.Service;

import com.BookReviewSystem.BookReviewSystem.Entity.Location;
import com.BookReviewSystem.BookReviewSystem.Entity.User;
import com.BookReviewSystem.BookReviewSystem.Repository.LocationRepository;
import com.BookReviewSystem.BookReviewSystem.Repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final LocationRepository locationRepository;

    public UserService(UserRepository userRepository,
                       LocationRepository locationRepository) {
        this.userRepository = userRepository;
        this.locationRepository = locationRepository;
    }

    public User createUser(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("A user with email "
                + user.getEmail() + " already exists.");
        }
        Location location = locationRepository.findById(
            user.getLocation().getId())
            .orElseThrow(() -> new RuntimeException(
                "Location not found with id: "
                + user.getLocation().getId()));
        user.setLocation(location);
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public List<User> getUsersByProvince(String province) {
        return userRepository.findByLocation_Province(province);
    }

    public List<User> getUsersByProvinceCode(String code) {
        return userRepository.findByLocation_ProvinceCode(code);
    }

    public List<User> getUsersByDistrict(String district) {
        return userRepository.findByLocation_District(district);
    }

    public List<User> getUsersBySector(String sector) {
        return userRepository.findByLocation_Sector(sector);
    }

    public List<User> getUsersByVillage(String village) {
        return userRepository.findByLocation_Village(village);
    }
}