package com.example.appointmentbooking.repository;

import com.example.appointmentbooking.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Doctor Repository - Database access layer for Doctor entity
 */
@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    List<Doctor> findBySpecialization(String specialization);

    List<Doctor> findByDepartment(String department);

    List<Doctor> findByIsAvailableTrue();

    Optional<Doctor> findByLicenseNumber(String licenseNumber);
}
