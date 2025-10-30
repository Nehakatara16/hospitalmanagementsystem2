package com.example.hospitalmanagementsystem.Controller;

import com.example.hospitalmanagementsystem.entity.Patient;
import com.example.hospitalmanagementsystem.Repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class RegistrationController {

    @Autowired
    private PatientRepository patientRepository;

    // Show registration page
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("patient", new Patient());
        return "register";
    }

    // Handle form submission
    @PostMapping("/register")
    public String registerPatient(@ModelAttribute("patient") Patient patient, Model model) {
        patientRepository.save(patient);
        model.addAttribute("message", "Registration successful!");
        return "success";
    }
}
