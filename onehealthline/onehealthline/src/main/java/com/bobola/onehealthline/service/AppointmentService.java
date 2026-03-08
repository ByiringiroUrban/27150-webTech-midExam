package com.bobola.onehealthline.service;

import com.bobola.onehealthline.model.Appointment;
import com.bobola.onehealthline.model.User;
import com.bobola.onehealthline.repository.AppointmentRepository;
import com.bobola.onehealthline.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * APPOINTMENT SERVICE
 * Handles Many-to-One relationships (Appointment -> Patient, Appointment -> Doctor)
 */
@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final UserRepository userRepository;

    public AppointmentService(AppointmentRepository appointmentRepository, UserRepository userRepository) {
        this.appointmentRepository = appointmentRepository;
        this.userRepository = userRepository;
    }

    /**
     * CREATE APPOINTMENT (Many-to-One relationship)
     * Logic: Sets both patient and doctor references before saving
     */
    public Appointment createAppointment(Appointment appointment, Long patientId, Long doctorId) {
        User patient = userRepository.findById(patientId).orElse(null);
        User doctor = userRepository.findById(doctorId).orElse(null);
        
        if (patient != null && doctor != null) {
            appointment.setPatient(patient);
            appointment.setDoctor(doctor);
            return appointmentRepository.save(appointment);
        }
        return null;
    }

    public List<Appointment> getAppointmentsByPatient(Long patientId) {
        return appointmentRepository.findByPatientId(patientId);
    }

    public List<Appointment> getAppointmentsByDoctor(Long doctorId) {
        return appointmentRepository.findByDoctorId(doctorId);
    }

    /**
     * PAGINATION with SORTING for appointments
     */
    public Page<Appointment> getAppointmentsWithPagination(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return appointmentRepository.findAll(pageable);
    }
}
