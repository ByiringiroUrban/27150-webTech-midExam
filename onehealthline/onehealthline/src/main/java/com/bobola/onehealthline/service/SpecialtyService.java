package com.bobola.onehealthline.service;

import com.bobola.onehealthline.model.Specialty;
import com.bobola.onehealthline.repository.SpecialtyRepository;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * SPECIALTY SERVICE
 * Used in Many-to-Many relationship with User (doctors)
 */
@Service
public class SpecialtyService {

    private final SpecialtyRepository specialtyRepository;

    public SpecialtyService(SpecialtyRepository specialtyRepository) {
        this.specialtyRepository = specialtyRepository;
    }

    public Specialty saveSpecialty(Specialty specialty) {
        return specialtyRepository.save(specialty);
    }

    public List<Specialty> getAllSpecialties() {
        return specialtyRepository.findAll();
    }

    public Specialty getSpecialtyById(Long id) {
        return specialtyRepository.findById(id).orElse(null);
    }

    public boolean specialtyExistsByName(String name) {
        return specialtyRepository.existsByName(name);
    }
}
