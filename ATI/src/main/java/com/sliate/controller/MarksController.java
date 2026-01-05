package com.sliate.controller;

import com.sliate.model.Marks;
import com.sliate.model.Student;
import com.sliate.service.GradeService;
import com.sliate.service.MarksService;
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
@RequestMapping("/admin/marks")
public class MarksController {
    
    @Autowired
    private MarksService marksService;
    
    @Autowired
    private StudentService studentService;
    
    @Autowired
    private GradeService gradeService;
    
    @GetMapping
    public String listMarks(Model model) {
        List<Student> students = studentService.findAll();
        model.addAttribute("students", students);
        return "admin/marks/list";
    }
    
    @GetMapping("/student/{studentId}")
    public String viewMarks(@PathVariable Long studentId, Model model) {
        Student student = studentService.findById(studentId)
            .orElseThrow(() -> new IllegalArgumentException("Invalid student ID: " + studentId));
        
        Marks marks = marksService.findByStudent(student).orElse(null);
        double gpa = 0.0;
        
        if (marks != null) {
            gpa = marksService.calculateGPA(marks);
        }
        
        model.addAttribute("student", student);
        model.addAttribute("marks", marks != null ? marks : new Marks());
        model.addAttribute("gpa", gpa);
        model.addAttribute("gradeService", gradeService);
        
        return "admin/marks/view";
    }
    
    @GetMapping("/student/{studentId}/edit")
    public String showMarksForm(@PathVariable Long studentId, Model model) {
        Student student = studentService.findById(studentId)
            .orElseThrow(() -> new IllegalArgumentException("Invalid student ID: " + studentId));
        
        Marks marks = marksService.findByStudent(student).orElse(new Marks());
        marks.setStudent(student);
        
        model.addAttribute("marks", marks);
        model.addAttribute("student", student);
        
        return "admin/marks/form";
    }
    
    @PostMapping("/save")
    public String saveMarks(@Valid @ModelAttribute Marks marks,
                           BindingResult result,
                           Model model,
                           RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("student", marks.getStudent());
            return "admin/marks/form";
        }
        
        marksService.save(marks);
        redirectAttributes.addFlashAttribute("success", "Marks saved successfully!");
        return "redirect:/admin/marks/student/" + marks.getStudent().getId();
    }
    
    @GetMapping("/delete/{id}")
    public String deleteMarks(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Marks marks = marksService.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Invalid marks ID: " + id));
        Long studentId = marks.getStudent().getId();
        marksService.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "Marks deleted successfully!");
        return "redirect:/admin/marks/student/" + studentId;
    }
}

