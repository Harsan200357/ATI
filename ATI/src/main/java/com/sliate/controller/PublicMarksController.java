package com.sliate.controller;

import com.sliate.model.Marks;
import com.sliate.model.Student;
import com.sliate.service.GradeService;
import com.sliate.service.MarksService;
import com.sliate.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/marks")
public class PublicMarksController {
    
    @Autowired
    private MarksService marksService;
    
    @Autowired
    private StudentService studentService;
    
    @Autowired
    private GradeService gradeService;
    
    @GetMapping("/student/{studentId}")
    public String viewMarks(@PathVariable Long studentId, Model model) {
        Student student = studentService.findById(studentId)
            .orElseThrow(() -> new IllegalArgumentException("Invalid student ID: " + studentId));
        
        var marksOpt = marksService.findByStudent(student);
        double gpa = 0.0;
        
        if (marksOpt.isPresent()) {
            Marks marks = marksOpt.get();
            gpa = marksService.calculateGPA(marks);
            model.addAttribute("marks", marks);
        } else {
            model.addAttribute("marks", null);
        }
        
        model.addAttribute("student", student);
        model.addAttribute("gpa", gpa);
        model.addAttribute("gradeService", gradeService);
        
        return "marks/view";
    }
}

