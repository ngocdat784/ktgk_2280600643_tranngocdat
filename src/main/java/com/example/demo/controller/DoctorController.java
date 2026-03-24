package com.example.demo.controller;

import com.example.demo.entity.Doctor;
import com.example.demo.entity.Department;
import com.example.demo.service.DoctorService;
import com.example.demo.repository.DepartmentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/doctor")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @Autowired
    private DepartmentRepository departmentRepository;

    // READ
    @GetMapping("")
    public String list(Model model) {
        model.addAttribute("doctorList", doctorService.getAllDoctors());
        return "doctor-list";
    }

    // CREATE FORM
    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        model.addAttribute("departments", departmentRepository.findAll());
        return "doctor-form";
    }

    // SAVE (CREATE + UPDATE)
    @PostMapping("/save")
    public String save(@ModelAttribute Doctor doctor) {
        doctorService.save(doctor);
        return "redirect:/admin/doctor";
    }

    // UPDATE FORM
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("doctor", doctorService.getById(id));
        model.addAttribute("departments", departmentRepository.findAll());
        return "doctor-form";
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        doctorService.delete(id);
        return "redirect:/admin/doctor";
    }
}