package com.sliate.service;

import com.sliate.model.Marks;
import com.sliate.model.Student;
import com.sliate.repository.MarksRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
public class MarksService {
    
    @Autowired
    private MarksRepository marksRepository;
    
    @Autowired
    private GradeService gradeService;
    
    public Marks save(Marks marks) {
        return marksRepository.save(marks);
    }
    
    public Optional<Marks> findByStudent(Student student) {
        return marksRepository.findByStudent(student);
    }
    
    public boolean existsByStudent(Student student) {
        return marksRepository.existsByStudent(student);
    }
    
    public void deleteById(Long id) {
        marksRepository.deleteById(id);
    }
    
    public Optional<Marks> findById(Long id) {
        return marksRepository.findById(id);
    }
    
    public double calculateGPA(Marks marks) {
        return gradeService.calculateGPA(
            marks.getComputerScience(),
            marks.getComputerNetworks(),
            marks.getImAndIs(),
            marks.getVisualApplicationProgramming(),
            marks.getWebDevelopment()
        );
    }
}
