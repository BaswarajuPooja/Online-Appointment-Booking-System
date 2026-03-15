// ...existing code...
package com.example.appointmentbooking.service;

import com.example.appointmentbooking.model.Appointment;
import com.example.appointmentbooking.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Appointment Service - Business logic for Appointment operations
 */
@Service
@Transactional
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    // ...existing methods...

    public Appointment bookAppointment(Appointment appointment) {
        if (appointment == null) {
            throw new IllegalArgumentException("Appointment cannot be null");
        }

        if (appointment.getDoctor() == null || appointment.getAppointmentDateTime() == null) {
            throw new IllegalArgumentException("Doctor and appointment date/time are required");
        }

        Long doctorId = appointment.getDoctor().getId();
        LocalDateTime dt = appointment.getAppointmentDateTime();

        boolean conflict = appointmentRepository.existsByDoctorIdAndAppointmentDateTime(doctorId, dt);
        if (conflict) {
            throw new IllegalStateException("Selected time slot is already booked for this doctor");
        }

        appointment.setStatus("SCHEDULED");
        appointment.setCreatedAt(System.currentTimeMillis());
        appointment.setUpdatedAt(System.currentTimeMillis());
        return appointmentRepository.save(appointment);
    }

    // ...existing methods updated similarly...
    public Appointment cancelAppointment(Long id) {
        Optional<Appointment> appointment = appointmentRepository.findById(id);
        if (appointment.isPresent()) {
            Appointment existingAppointment = appointment.get();
            existingAppointment.setStatus("CANCELLED");
            existingAppointment.setUpdatedAt(System.currentTimeMillis());
            return appointmentRepository.save(existingAppointment);
        }
        throw new RuntimeException("Appointment not found");
    }

    public Appointment completeAppointment(Long id, String notes) {
        Optional<Appointment> appointment = appointmentRepository.findById(id);
        if (appointment.isPresent()) {
            Appointment existingAppointment = appointment.get();
            existingAppointment.setStatus("COMPLETED");
            existingAppointment.setNotes(notes);
            existingAppointment.setUpdatedAt(System.currentTimeMillis());
            return appointmentRepository.save(existingAppointment);
        }
        throw new RuntimeException("Appointment not found");
    }

    public Appointment updateAppointment(Long id, Appointment appointmentDetails) {
        Optional<Appointment> appointment = appointmentRepository.findById(id);
        if (appointment.isPresent()) {
            Appointment existingAppointment = appointment.get();
            existingAppointment.setAppointmentDateTime(appointmentDetails.getAppointmentDateTime());
            existingAppointment.setReason(appointmentDetails.getReason());
            existingAppointment.setUpdatedAt(System.currentTimeMillis());
            return appointmentRepository.save(existingAppointment);
        }
        throw new RuntimeException("Appointment not found");
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    public Optional<Appointment> getAppointmentById(Long id) {
        return appointmentRepository.findById(id);
    }

    public Optional<Appointment> getAppointmentByIdOptional(Long id) {
        return appointmentRepository.findById(id);
    }

    public List<Appointment> getAppointmentsByPatient(Long patientId) {
        return appointmentRepository.findByPatientId(patientId);
    }

    public List<Appointment> getAppointmentsByDoctor(Long doctorId) {
        return appointmentRepository.findByDoctorId(doctorId);
    }

    public List<Appointment> getAppointmentsByStatus(String status) {
        return appointmentRepository.findByStatus(status);
    }

    public void deleteAppointment(Long id) {
        appointmentRepository.deleteById(id);
    }
}