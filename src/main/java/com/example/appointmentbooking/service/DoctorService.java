package com.example.appointmentbooking.service;

import com.example.appointmentbooking.model.Doctor;
import com.example.appointmentbooking.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Doctor Service - Business logic for Doctor operations
 */
@Service
@Transactional
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    /**
     * Get all doctors
     */
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    /**
     * Get doctor by ID
     */
    public Optional<Doctor> getDoctorById(Long id) {
        return doctorRepository.findById(id);
    }

    /**
     * Get doctors by specialization
     */
    public List<Doctor> getDoctorsBySpecialization(String specialization) {
        return doctorRepository.findBySpecialization(specialization);
    }

    /**
     * Get doctors by department
     */
    public List<Doctor> getDoctorsByDepartment(String department) {
        return doctorRepository.findByDepartment(department);
    }

    /**
     * Get available doctors
     */
    public List<Doctor> getAvailableDoctors() {
        return doctorRepository.findByIsAvailableTrue();
    }

    /**
     * Add new doctor
     */
    public Doctor addDoctor(Doctor doctor) {
        doctor.setIsAvailable(true);
        return doctorRepository.save(doctor);
    }

    /**
     * Update doctor
     */
    public Doctor updateDoctor(Long id, Doctor doctorDetails) {
        Optional<Doctor> doctor = doctorRepository.findById(id);
        if (doctor.isPresent()) {
            Doctor existingDoctor = doctor.get();
            existingDoctor.setSpecialization(doctorDetails.getSpecialization());
            existingDoctor.setDepartment(doctorDetails.getDepartment());
            existingDoctor.setQualifications(doctorDetails.getQualifications());
            existingDoctor.setExperience(doctorDetails.getExperience());
            existingDoctor.setUpdatedAt(System.currentTimeMillis());
            return doctorRepository.save(existingDoctor);
        }
        throw new RuntimeException("Doctor not found");
    }

    /**
     * Delete doctor
     */
    public void deleteDoctor(Long id) {
        doctorRepository.deleteById(id);
    }

    /**
     * Update doctor availability
     */
    public Doctor updateDoctorAvailability(Long id, Boolean isAvailable) {
        Optional<Doctor> doctor = doctorRepository.findById(id);
        if (doctor.isPresent()) {
            Doctor existingDoctor = doctor.get();
            existingDoctor.setIsAvailable(isAvailable);
            existingDoctor.setUpdatedAt(System.currentTimeMillis());
            return doctorRepository.save(existingDoctor);
        }
        throw new RuntimeException("Doctor not found");
    }
}
