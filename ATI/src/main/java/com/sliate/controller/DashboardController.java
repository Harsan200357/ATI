package com.sliate.controller;

import com.sliate.model.Student;
import com.sliate.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/dashboard")
public class DashboardController {
    
    @Autowired
    private StudentService studentService;
    
    @GetMapping
    public String dashboard(@RequestParam(value = "search", required = false) String search,
                           Authentication authentication,
                           Model model) {
        List<Student> students;
        
        if (search != null && !search.trim().isEmpty()) {
            students = studentService.search(search);
        } else {
            students = studentService.findAll();
        }
        
        boolean isAdmin = authentication.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ADMIN"));
        
        model.addAttribute("students", students);
        model.addAttribute("search", search);
        model.addAttribute("isAdmin", isAdmin);
        
        return "dashboard";
    }
}

