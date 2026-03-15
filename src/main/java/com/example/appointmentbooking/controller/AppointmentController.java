package com.example.appointmentbooking.controller;

import com.example.appointmentbooking.model.Appointment;
import com.example.appointmentbooking.model.Doctor;
import com.example.appointmentbooking.model.User;
import com.example.appointmentbooking.service.AppointmentService;
import com.example.appointmentbooking.service.DoctorService;
import com.example.appointmentbooking.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.logging.Logger;

@Controller
@RequestMapping("/appointments")
public class AppointmentController {

    private static final Logger logger = Logger.getLogger(AppointmentController.class.getName());

    @Autowired
    private DoctorService doctorService;

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private UserService userService;

    @GetMapping("")
    public String listAppointments(Model model) {
        model.addAttribute("appointments", appointmentService.getAllAppointments());
        return "appointments-list";
    }

    @GetMapping("/book")
    public String showBookForm(Model model) {
        model.addAttribute("doctors", doctorService.getAllDoctors());
        return "book-appointment";
    }

    @PostMapping("/book")
    public String bookAppointment(@RequestParam(required = false) Long doctorId,
                                  @RequestParam(required = false) String appointmentDate,
                                  @RequestParam(required = false) String appointmentTime,
                                  @RequestParam(required = false) String reason,
                                  @AuthenticationPrincipal UserDetails currentUser,
                                  Model model) {
        try {
            logger.info("Booking request - doctorId=" + doctorId + " date=" + appointmentDate + " time=" + appointmentTime);

            if (doctorId == null) {
                throw new IllegalArgumentException("Please select a doctor.");
            }
            if (appointmentDate == null || appointmentDate.isBlank()) {
                throw new IllegalArgumentException("Please select a valid date.");
            }
            if (appointmentTime == null || appointmentTime.isBlank()) {
                throw new IllegalArgumentException("Please select a valid time.");
            }

            Optional<Doctor> optDoc = doctorService.getDoctorById(doctorId);
            if (optDoc.isEmpty()) {
                throw new IllegalArgumentException("Selected doctor not found.");
            }
            Doctor doctor = optDoc.get();

            if (currentUser == null) {
                throw new IllegalStateException("You must be logged in to book an appointment.");
            }
            User patient = userService.findByEmail(currentUser.getUsername());
            if (patient == null) {
                throw new IllegalStateException("Patient profile not found for current user.");
            }

            String dateTimeStr = appointmentDate + "T" + appointmentTime;
            LocalDateTime appointmentDateTime;
            try {
                appointmentDateTime = LocalDateTime.parse(dateTimeStr);
            } catch (Exception ex) {
                logger.warning("Failed to parse datetime: " + dateTimeStr + " -> " + ex.getMessage());
                throw new IllegalArgumentException("Invalid date/time format.");
            }

            Appointment appointment = new Appointment();
            appointment.setDoctor(doctor);
            appointment.setPatient(patient);
            appointment.setAppointmentDateTime(appointmentDateTime);
            appointment.setReason(reason);

            appointmentService.bookAppointment(appointment);

            return "redirect:/appointments/my-appointments";
        } catch (IllegalArgumentException ex) {
            logger.warning("Validation error while booking: " + ex.getMessage());
            model.addAttribute("error", ex.getMessage());
        } catch (IllegalStateException ex) {
            logger.warning("Auth/state error while booking: " + ex.getMessage());
            model.addAttribute("error", ex.getMessage());
        } catch (Exception ex) {
            logger.severe("Unexpected error while booking: " + ex.getMessage());
            ex.printStackTrace();
            model.addAttribute("error", "Unable to book appointment. Please try again or contact support.");
        }

        model.addAttribute("doctors", doctorService.getAllDoctors());
        model.addAttribute("selectedDoctorId", doctorId);
        model.addAttribute("appointmentDate", appointmentDate);
        model.addAttribute("appointmentTime", appointmentTime);
        model.addAttribute("reason", reason);
        return "book-appointment";
    }

    @GetMapping("/my-appointments")
    public String viewMyAppointments(@AuthenticationPrincipal UserDetails currentUser, Model model) {
        if (currentUser == null) {
            model.addAttribute("error", "You must be logged in to view appointments.");
            return "my-appointments";
        }
        User patient = userService.findByEmail(currentUser.getUsername());
        if (patient == null) {
            model.addAttribute("error", "Patient profile not found.");
            return "my-appointments";
        }
        model.addAttribute("appointments", appointmentService.getAppointmentsByPatient(patient.getId()));
        return "my-appointments";
    }

    @PostMapping("/{id}/cancel")
    public String cancelAppointmentPost(@PathVariable Long id,
                                         @AuthenticationPrincipal UserDetails currentUser,
                                         RedirectAttributes redirectAttrs) {
        logger.info("CANCEL REQUEST RECEIVED - id=" + id + ", user=" + (currentUser != null ? currentUser.getUsername() : "NULL"));
        try {
            if (currentUser == null) {
                logger.warning("CANCEL FAILED: User not authenticated");
                redirectAttrs.addFlashAttribute("error", "You must be logged in to cancel an appointment.");
                return "redirect:/appointments/my-appointments";
            }

            logger.info("CANCEL IN PROGRESS: Calling appointmentService.cancelAppointment(" + id + ")");
            appointmentService.cancelAppointment(id);
            logger.info("CANCEL SUCCESS: Appointment " + id + " has been canceled.");
            redirectAttrs.addFlashAttribute("success", "Your appointment has been canceled.");
        } catch (RuntimeException rex) {
            logger.warning("CANCEL FAILED (RuntimeException): " + rex.getMessage());
            rex.printStackTrace();
            String msg = rex.getMessage();
            if (msg != null && msg.toLowerCase().contains("not found")) {
                redirectAttrs.addFlashAttribute("error", "Appointment not found or already canceled.");
            } else {
                redirectAttrs.addFlashAttribute("error", "Unable to cancel the appointment. Please try again.");
            }
        } catch (Exception ex) {
            logger.severe("CANCEL FAILED (Exception): " + ex.getMessage());
            ex.printStackTrace();
            redirectAttrs.addFlashAttribute("error", "Unable to cancel the appointment. Please try again.");
        }
        return "redirect:/appointments/my-appointments";
    }

    @GetMapping("/{id}/cancel")
    public String cancelAppointmentGet(@PathVariable Long id,
                                        @AuthenticationPrincipal UserDetails currentUser,
                                        RedirectAttributes redirectAttrs) {
        try {
            if (currentUser == null) {
                redirectAttrs.addFlashAttribute("error", "You must be logged in to cancel an appointment.");
                return "redirect:/appointments/my-appointments";
            }

            appointmentService.cancelAppointment(id);
            redirectAttrs.addFlashAttribute("success", "Your appointment has been canceled.");
        } catch (RuntimeException rex) {
            logger.warning("Cancel failed (GET): " + rex.getMessage());
            String msg = rex.getMessage();
            if (msg != null && msg.toLowerCase().contains("not found")) {
                redirectAttrs.addFlashAttribute("error", "Appointment not found or already canceled.");
            } else {
                redirectAttrs.addFlashAttribute("error", "Unable to cancel the appointment. Please try again.");
            }
        } catch (Exception ex) {
            logger.severe("Error cancelling appointment (GET): " + ex.getMessage());
            redirectAttrs.addFlashAttribute("error", "Unable to cancel the appointment. Please try again.");
        }
        return "redirect:/appointments/my-appointments";
    }

    @GetMapping("/{id}")
    public String viewAppointment(@PathVariable Long id, Model model) {
        try {
            Optional<Appointment> appointmentOpt = appointmentService.getAppointmentByIdOptional(id);
            if (appointmentOpt.isEmpty()) {
                model.addAttribute("error", "Appointment not found.");
                return "error";
            }
            model.addAttribute("appointment", appointmentOpt.get());
            return "appointment-detail";
        } catch (Exception ex) {
            logger.severe("Error loading appointment: " + ex.getMessage());
            model.addAttribute("error", "Unable to load appointment details.");
            return "error";
        }
    }
}