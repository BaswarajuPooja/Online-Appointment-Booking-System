package com.example.appointmentbooking.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Home Controller - Handles home page route
 * Purpose: Shows the main landing page
 */
@Controller
public class HomeController {

    // Shows homepage when user visits http://localhost:8080/
    @GetMapping("/")
    public String home() {
        return "index";  // Returns index.html template
    }
}
