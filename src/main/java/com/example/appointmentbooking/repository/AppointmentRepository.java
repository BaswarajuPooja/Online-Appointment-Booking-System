package com.example.appointmentbooking.repository;

import com.example.appointmentbooking.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Appointment Repository - Database access layer for Appointment entity
 */
@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    List<Appointment> findByPatientId(Long patientId);

    List<Appointment> findByDoctorId(Long doctorId);

    List<Appointment> findByStatus(String status);

    // check if a doctor already has an appointment at the given datetime
    boolean existsByDoctorIdAndAppointmentDateTime(Long doctorId, java.time.LocalDateTime appointmentDateTime);

    // helper to find appointments for a doctor within a time range
    List<Appointment> findByDoctorIdAndAppointmentDateTimeBetween(Long doctorId, java.time.LocalDateTime start, java.time.LocalDateTime end);

    List<Appointment> findByAppointmentDateTimeBetween(LocalDateTime startDate, LocalDateTime endDate);

    List<Appointment> findByDoctorIdAndStatus(Long doctorId, String status);
}
