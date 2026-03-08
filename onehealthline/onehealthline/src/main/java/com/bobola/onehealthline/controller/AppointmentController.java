package com.bobola.onehealthline.controller;

import com.bobola.onehealthline.model.Appointment;
import com.bobola.onehealthline.service.AppointmentService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * APPOINTMENT CONTROLLER
 * Demonstrates One-to-Many relationship (Requirement #5)
 * One patient has MANY appointments
 * One doctor has MANY appointments
 */
@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    /**
     * CREATE APPOINTMENT (One-to-Many relationship)
     * POST /api/appointments?patientId=1&doctorId=2
     * 
     * Relationship mapping and foreign key usage:
     * - appointments table has patient_id and doctor_id foreign keys
     * - @ManyToOne on Appointment points to User
     * - @JoinColumn specifies the FK column name
     */
    @PostMapping
    public ResponseEntity<Appointment> createAppointment(
            @RequestBody Appointment appointment,
            @RequestParam Long patientId,
            @RequestParam Long doctorId) {
        
        Appointment saved = appointmentService.createAppointment(appointment, patientId, doctorId);
        if (saved != null) {
            return ResponseEntity.ok(saved);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * GET APPOINTMENTS BY PATIENT
     * GET /api/appointments/patient/1
     */
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<Appointment>> getAppointmentsByPatient(@PathVariable Long patientId) {
        return ResponseEntity.ok(appointmentService.getAppointmentsByPatient(patientId));
    }

    /**
     * GET APPOINTMENTS BY DOCTOR
     * GET /api/appointments/doctor/1
     */
    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<Appointment>> getAppointmentsByDoctor(@PathVariable Long doctorId) {
        return ResponseEntity.ok(appointmentService.getAppointmentsByDoctor(doctorId));
    }

    /**
     * GET APPOINTMENTS WITH PAGINATION
     * GET /api/appointments/page?page=0&size=10&sortBy=appointmentDate
     */
    @GetMapping("/page")
    public ResponseEntity<Page<Appointment>> getAppointmentsWithPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "appointmentDate") String sortBy) {
        
        return ResponseEntity.ok(appointmentService.getAppointmentsWithPagination(page, size, sortBy));
    }
}
