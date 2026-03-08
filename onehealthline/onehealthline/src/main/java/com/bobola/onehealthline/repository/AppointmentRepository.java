package com.bobola.onehealthline.repository;

import com.bobola.onehealthline.model.Appointment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * APPOINTMENT REPOSITORY
 */
@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    /**
     * Find all appointments for a patient
     */
    List<Appointment> findByPatientId(Long patientId);

    /**
     * Find all appointments for a doctor
     */
    List<Appointment> findByDoctorId(Long doctorId);

    /**
     * Pagination support for appointments
     */
    Page<Appointment> findAll(Pageable pageable);
}
