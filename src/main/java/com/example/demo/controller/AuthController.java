package com.example.demo.controller;

import com.example.demo.entity.Patient;
import com.example.demo.repository.PatientRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @Autowired
    private PatientRepository patientRepository;

    // HIỂN THỊ FORM
    @GetMapping("/register")
    public String showRegister(Model model) {
        model.addAttribute("patient", new Patient());
        return "register";
    }

    // XỬ LÝ ĐĂNG KÝ
    @PostMapping("/register")
    public String register(@ModelAttribute Patient patient) {

        // gán role mặc định (phòng trường hợp null)
        patient.setRole("PATIENT");

        patientRepository.save(patient);

        return "redirect:/login"; // hoặc redirect home
    }
}