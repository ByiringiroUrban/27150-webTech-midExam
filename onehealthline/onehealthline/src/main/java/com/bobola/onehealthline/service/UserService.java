package com.bobola.onehealthline.service;

import com.bobola.onehealthline.model.Specialty;
import com.bobola.onehealthline.model.User;
import com.bobola.onehealthline.repository.SpecialtyRepository;
import com.bobola.onehealthline.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * USER SERVICE
 * Contains business logic including Sorting and Pagination
 */
@Service
public class UserService {

    private final UserRepository userRepository;
    private final SpecialtyRepository specialtyRepository;

    public UserService(UserRepository userRepository, SpecialtyRepository specialtyRepository) {
        this.userRepository = userRepository;
        this.specialtyRepository = specialtyRepository;
    }

    public User saveUser(User user) {
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    /**
     * existsBy() METHOD (Requirement #7)
     * Logic: Returns true/false without loading the entire entity
     * More efficient than findByEmail() when you only need to check existence
     */
    public boolean userExistsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    /**
     * FIND USERS BY PROVINCE (Requirement #8)
     * Logic: Uses the repository method that navigates User -> Location -> provinceCode
     */
    public List<User> getUsersByProvinceCode(String provinceCode) {
        return userRepository.findByLocationProvinceCode(provinceCode);
    }

    public List<User> getUsersByProvinceName(String provinceName) {
        return userRepository.findByLocationProvinceName(provinceName);
    }

    /**
     * PAGINATION (Requirement #3)
     * Logic: Instead of loading ALL users, load only a "page" of users
     * Example: page=0, size=10 means first 10 users
     * 
     * WHY PAGINATION IMPROVES PERFORMANCE:
     * - Loads only needed data from database
     * - Reduces memory usage
     * - Faster response times for large datasets
     */
    public Page<User> getUsersWithPagination(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return userRepository.findAll(pageable);
    }

    /**
     * SORTING (Requirement #3)
     * Logic: Sort allows ordering results by a field (name, email, etc.)
     * Sort.Direction.ASC = A to Z (ascending)
     * Sort.Direction.DESC = Z to A (descending)
     */
    public Page<User> getUsersWithPaginationAndSorting(int page, int size, String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase("desc") 
            ? Sort.by(sortBy).descending() 
            : Sort.by(sortBy).ascending();
        
        Pageable pageable = PageRequest.of(page, size, sort);
        return userRepository.findAll(pageable);
    }

    /**
     * FILTER BY ROLE WITH PAGINATION
     * Example usage: find all DOCTORS or all PATIENTS
     */
    public Page<User> getUsersByRoleWithPagination(String role, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return userRepository.findByRole(role, pageable);
    }

    /**
     * MANY-TO-MANY: Add specialty to a doctor
     */
    public User addSpecialtyToUser(Long userId, Long specialtyId) {
        User user = userRepository.findById(userId).orElse(null);
        Specialty specialty = specialtyRepository.findById(specialtyId).orElse(null);
        
        if (user != null && specialty != null) {
            user.getSpecialties().add(specialty);
            return userRepository.save(user);
        }
        return null;
    }
}
