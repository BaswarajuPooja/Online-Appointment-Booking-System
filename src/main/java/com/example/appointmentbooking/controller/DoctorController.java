package com.example.appointmentbooking.controller;

import com.example.appointmentbooking.model.Doctor;
import com.example.appointmentbooking.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Doctor Controller - Handles doctor-related requests
 */
@Controller
@RequestMapping("/doctors")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @GetMapping("")
    public String getAllDoctors(Model model) {
        try {
            System.out.println("Loading doctors list...");
            List<Doctor> doctors = doctorService.getAllDoctors();
            System.out.println("Found " + (doctors != null ? doctors.size() : 0) + " doctors");
            
            if (doctors == null) {
                System.out.println("Doctors list is null");
                doctors = new java.util.ArrayList<>();
            }
            
            model.addAttribute("doctors", doctors);
            System.out.println("Doctors added to model successfully");
            return "doctors-list";
        } catch (Exception ex) {
            System.err.println("Error loading doctors: " + ex.getMessage());
            ex.printStackTrace();
            model.addAttribute("error", "Unable to load doctors. Error: " + ex.getMessage());
            model.addAttribute("doctors", new java.util.ArrayList<>());
            return "doctors-list";
        }
    }

    @GetMapping("/{id}")
    public String getDoctorDetails(@PathVariable Long id, Model model) {
        Optional<Doctor> doctor = doctorService.getDoctorById(id);
        if (doctor.isPresent()) {
            model.addAttribute("doctor", doctor.get());
            return "doctor-details";
        }
        return "redirect:/doctors";
    }

    @GetMapping("/specialization/{specialization}")
    public String getDoctorsBySpecialization(@PathVariable String specialization, Model model) {
        List<Doctor> doctors = doctorService.getDoctorsBySpecialization(specialization);
        model.addAttribute("doctors", doctors);
        model.addAttribute("specialization", specialization);
        return "doctors-list";
    }

    @GetMapping("/department/{department}")
    public String getDoctorsByDepartment(@PathVariable String department, Model model) {
        List<Doctor> doctors = doctorService.getDoctorsByDepartment(department);
        model.addAttribute("doctors", doctors);
        model.addAttribute("department", department);
        return "doctors-list";
    }

    @GetMapping("/available")
    public String getAvailableDoctors(Model model) {
        List<Doctor> doctors = doctorService.getAvailableDoctors();
        model.addAttribute("doctors", doctors);
        return "doctors-list";
    }

    @GetMapping("/add")
    public String showAddDoctorForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        return "add-doctor";
    }

    @PostMapping("/add")
    public String addDoctor(@ModelAttribute Doctor doctor) {
        doctorService.addDoctor(doctor);
        return "redirect:/doctors";
    }

    @PostMapping("/{id}/update")
    public String updateDoctor(@PathVariable Long id, @ModelAttribute Doctor doctorDetails) {
        doctorService.updateDoctor(id, doctorDetails);
        return "redirect:/doctors/" + id;
    }

    @GetMapping("/{id}/delete")
    public String deleteDoctor(@PathVariable Long id) {
        doctorService.deleteDoctor(id);
        return "redirect:/doctors";
    }
}
