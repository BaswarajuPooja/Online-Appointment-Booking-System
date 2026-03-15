package com.example.appointmentbooking.config;

import com.example.appointmentbooking.model.Doctor;
import com.example.appointmentbooking.model.User;
import com.example.appointmentbooking.repository.DoctorRepository;
import com.example.appointmentbooking.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Check if doctors already exist
        if (doctorRepository.count() < 8) {
            System.out.println("Loading sample doctors into database...");
            
            try {
                // Sample doctors data with unique phone numbers
                addDoctor("Michael", "Chen", "michael.chen@hospital.com", "9876543220", 
                        "MD from Harvard", "Orthopedic Surgery", "Medical Sciences", "12 years", "12");
                
                addDoctor("Lisa", "Anderson", "lisa.anderson@hospital.com", "9876543221", 
                        "MD from Johns Hopkins", "Dermatology", "Medical Sciences", "9 years", "9");
                
                addDoctor("Robert", "Martinez", "robert.martinez@hospital.com", "9876543222", 
                        "MD from Stanford", "Psychiatry", "Medical Sciences", "15 years", "15");
                
                addDoctor("Jennifer", "Lee", "jennifer.lee@hospital.com", "9876543223", 
                        "MD from Yale", "Ophthalmology", "Medical Sciences", "11 years", "11");
                
                addDoctor("David", "Park", "david.park@hospital.com", "9876543224", 
                        "MD from Columbia", "Gastroenterology", "Medical Sciences", "14 years", "14");
                
                addDoctor("Amanda", "Wilson", "amanda.wilson@hospital.com", "9876543225", 
                        "MD from Duke", "Otolaryngology (ENT)", "Medical Sciences", "10 years", "10");
                
                addDoctor("James", "Thompson", "james.thompson@hospital.com", "9876543226", 
                        "MD from Northwestern", "Cardiology", "Medical Sciences", "16 years", "16");
                
                addDoctor("Sarah", "Jackson", "sarah.jackson@hospital.com", "9876543227", 
                        "MD from Penn", "Pediatrics", "Medical Sciences", "13 years", "13");
                
                System.out.println("Sample doctors loaded successfully!");
            } catch (Exception e) {
                System.out.println("Error loading sample doctors: " + e.getMessage());
            }
        } else {
            System.out.println("Doctors already exist in the database. Skipping data load.");
        }
    }

    private void addDoctor(String firstName, String lastName, String email, String phone, 
                          String qualifications, String specialization, String department, String experience, String yearsExp) {
        // Check if user already exists
        if (userRepository.findByEmail(email).isEmpty()) {
            // Create User
            User user = new User();
            user.setFirstName(firstName);
            user.setLastName(lastName);
            user.setEmail(email);
            user.setPhoneNumber(phone);
            user.setPassword(passwordEncoder.encode("password123")); // Default password
            user.setUserRole("DOCTOR");
            user = userRepository.save(user);

            // Create Doctor
            Doctor doctor = new Doctor();
            doctor.setUser(user);
            doctor.setQualifications(qualifications);
            doctor.setSpecialization(specialization);
            doctor.setDepartment(department);
            doctor.setExperience(experience);
            doctor.setLicenseNumber("LIC" + System.currentTimeMillis());
            doctor.setIsAvailable(true);
            
            doctorRepository.save(doctor);
            System.out.println("Added doctor: " + firstName + " " + lastName + " (" + specialization + ")");
        }
    }
}
