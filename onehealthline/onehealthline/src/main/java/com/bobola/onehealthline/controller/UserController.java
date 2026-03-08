package com.bobola.onehealthline.controller;

import com.bobola.onehealthline.model.User;
import com.bobola.onehealthline.service.UserService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * USER CONTROLLER
 * Contains endpoints for pagination, sorting, and province filtering
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * CREATE USER
     * POST /api/users
     */
    @PostMapping
    public ResponseEntity<User> createUser(@Valid @RequestBody User user) {
        return ResponseEntity.ok(userService.saveUser(user));
    }

    /**
     * GET ALL USERS (no pagination)
     * GET /api/users
     */
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    /**
     * GET USER BY ID
     * GET /api/users/1
     */
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);
        if (user != null) {
            return ResponseEntity.ok(user);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * existsBy() ENDPOINT (Requirement #7)
     * GET /api/users/exists?email=test@test.com
     * 
     * Logic: Checks if email already exists in database
     * Useful for: Registration validation
     */
    @GetMapping("/exists")
    public ResponseEntity<Boolean> checkEmailExists(@RequestParam String email) {
        return ResponseEntity.ok(userService.userExistsByEmail(email));
    }

    /**
     * FIND USERS BY PROVINCE (Requirement #8)
     * GET /api/users/province?code=KG
     * GET /api/users/province?name=Kigali City
     * 
     * Query Logic:
     * - Uses repository method findByLocationProvinceCode() or findByLocationProvinceName()
     * - Spring Data JPA creates JOIN query: users JOIN locations WHERE province_code = ?
     */
    @GetMapping("/province")
    public ResponseEntity<List<User>> getUsersByProvince(
            @RequestParam(required = false) String code,
            @RequestParam(required = false) String name) {
        
        if (code != null) {
            return ResponseEntity.ok(userService.getUsersByProvinceCode(code));
        } else if (name != null) {
            return ResponseEntity.ok(userService.getUsersByProvinceName(name));
        }
        return ResponseEntity.badRequest().build();
    }

    /**
     * PAGINATION ENDPOINT (Requirement #3)
     * GET /api/users/page?page=0&size=10
     * 
     * How pagination works:
     * - page: which page to get (starts from 0)
     * - size: how many items per page
     * 
     * Performance improvement:
     * - Database only loads requested records (LIMIT and OFFSET)
     * - Less memory usage
     * - Faster response
     */
    @GetMapping("/page")
    public ResponseEntity<Page<User>> getUsersWithPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        return ResponseEntity.ok(userService.getUsersWithPagination(page, size));
    }

    /**
     * PAGINATION + SORTING ENDPOINT (Requirement #3)
     * GET /api/users/page/sorted?page=0&size=10&sortBy=name&direction=asc
     * 
     * How sorting works:
     * - sortBy: field name to sort by (name, email, etc.)
     * - direction: asc (A-Z) or desc (Z-A)
     * - Uses Sort class from Spring Data
     */
    @GetMapping("/page/sorted")
    public ResponseEntity<Page<User>> getUsersWithPaginationAndSorting(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {
        
        return ResponseEntity.ok(userService.getUsersWithPaginationAndSorting(page, size, sortBy, direction));
    }

    /**
     * GET USERS BY ROLE WITH PAGINATION
     * Example:
     *   - GET /api/users/role/DOCTOR?page=0&size=10
     *   - GET /api/users/role/PATIENT?page=0&size=10
     *
     * Logic:
     * - Uses repository method findByRole(role, pageable)
     * - Demonstrates filtering + pagination together
     */
    @GetMapping("/role/{role}")
    public ResponseEntity<Page<User>> getUsersByRole(
            @PathVariable String role,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        // Normalize role to upper case (PATIENT/DOCTOR)
        String normalizedRole = role.toUpperCase();
        return ResponseEntity.ok(userService.getUsersByRoleWithPagination(normalizedRole, page, size));
    }

    /**
     * ADD SPECIALTY TO USER (Many-to-Many relationship)
     * POST /api/users/1/specialties/2
     */
    @PostMapping("/{userId}/specialties/{specialtyId}")
    public ResponseEntity<User> addSpecialtyToUser(
            @PathVariable Long userId,
            @PathVariable Long specialtyId) {
        
        User user = userService.addSpecialtyToUser(userId, specialtyId);
        if (user != null) {
            return ResponseEntity.ok(user);
        }
        return ResponseEntity.notFound().build();
    }
}
