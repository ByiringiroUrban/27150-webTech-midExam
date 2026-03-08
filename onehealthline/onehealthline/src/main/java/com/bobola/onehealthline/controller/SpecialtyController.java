package com.bobola.onehealthline.controller;

import com.bobola.onehealthline.model.Specialty;
import com.bobola.onehealthline.service.SpecialtyService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * SPECIALTY CONTROLLER
 * Used in Many-to-Many relationship with doctors
 */
@RestController
@RequestMapping("/api/specialties")
public class SpecialtyController {

    private final SpecialtyService specialtyService;

    public SpecialtyController(SpecialtyService specialtyService) {
        this.specialtyService = specialtyService;
    }

    /**
     * CREATE SPECIALTY
     * POST /api/specialties
     */
    @PostMapping
    public ResponseEntity<Specialty> createSpecialty(@Valid @RequestBody Specialty specialty) {
        return ResponseEntity.ok(specialtyService.saveSpecialty(specialty));
    }

    /**
     * GET ALL SPECIALTIES
     * GET /api/specialties
     */
    @GetMapping
    public ResponseEntity<List<Specialty>> getAllSpecialties() {
        return ResponseEntity.ok(specialtyService.getAllSpecialties());
    }

    /**
     * GET SPECIALTY BY ID
     * GET /api/specialties/1
     */
    @GetMapping("/{id}")
    public ResponseEntity<Specialty> getSpecialtyById(@PathVariable Long id) {
        Specialty specialty = specialtyService.getSpecialtyById(id);
        if (specialty != null) {
            return ResponseEntity.ok(specialty);
        }
        return ResponseEntity.notFound().build();
    }
}
