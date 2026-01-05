package com.sliate.controller;

import com.sliate.model.Department;
import com.sliate.model.Student;
import com.sliate.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/admin/students")
public class StudentController {
    
    @Autowired
    private StudentService studentService;
    
    @GetMapping
    public String listStudents(Model model) {
        List<Student> students = studentService.findAll();
        model.addAttribute("students", students);
        return "admin/students/list";
    }
    
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("departments", Department.values());
        return "admin/students/form";
    }
    
    @PostMapping("/save")
    public String saveStudent(@Valid @ModelAttribute Student student,
                             BindingResult result,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("departments", Department.values());
            return "admin/students/form";
        }
        
        if (student.getId() == null && studentService.existsByRegistrationNumber(student.getRegistrationNumber())) {
            result.rejectValue("registrationNumber", "error.registrationNumber", "Registration number already exists");
            model.addAttribute("departments", Department.values());
            return "admin/students/form";
        }
        
        if (student.getId() != null) {
            Student existing = studentService.findById(student.getId()).orElse(null);
            if (existing != null && !existing.getRegistrationNumber().equals(student.getRegistrationNumber())) {
                if (studentService.existsByRegistrationNumber(student.getRegistrationNumber())) {
                    result.rejectValue("registrationNumber", "error.registrationNumber", "Registration number already exists");
                    model.addAttribute("departments", Department.values());
                    return "admin/students/form";
                }
            }
        }
        
        studentService.save(student);
        redirectAttributes.addFlashAttribute("success", "Student saved successfully!");
        return "redirect:/admin/students";
    }
    
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Student student = studentService.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Invalid student ID: " + id));
        model.addAttribute("student", student);
        model.addAttribute("departments", Department.values());
        return "admin/students/form";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        studentService.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "Student deleted successfully!");
        return "redirect:/admin/students";
    }
}

