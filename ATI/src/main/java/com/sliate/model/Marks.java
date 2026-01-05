package com.sliate.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "marks")
public class Marks {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;
    
    @NotNull(message = "Computer Science marks are required")
    @Min(value = 0, message = "Marks must be at least 0")
    @Max(value = 100, message = "Marks must be at most 100")
    @Column(nullable = false)
    private Double computerScience;
    
    @NotNull(message = "Computer Networks marks are required")
    @Min(value = 0, message = "Marks must be at least 0")
    @Max(value = 100, message = "Marks must be at most 100")
    @Column(nullable = false)
    private Double computerNetworks;
    
    @NotNull(message = "IM & IS marks are required")
    @Min(value = 0, message = "Marks must be at least 0")
    @Max(value = 100, message = "Marks must be at most 100")
    @Column(nullable = false)
    private Double imAndIs;
    
    @NotNull(message = "Visual Application Programming marks are required")
    @Min(value = 0, message = "Marks must be at least 0")
    @Max(value = 100, message = "Marks must be at most 100")
    @Column(nullable = false)
    private Double visualApplicationProgramming;
    
    @NotNull(message = "Web Development marks are required")
    @Min(value = 0, message = "Marks must be at least 0")
    @Max(value = 100, message = "Marks must be at most 100")
    @Column(nullable = false)
    private Double webDevelopment;
    
    public Marks() {}
    
    public Marks(Student student, Double computerScience, Double computerNetworks, 
                 Double imAndIs, Double visualApplicationProgramming, Double webDevelopment) {
        this.student = student;
        this.computerScience = computerScience;
        this.computerNetworks = computerNetworks;
        this.imAndIs = imAndIs;
        this.visualApplicationProgramming = visualApplicationProgramming;
        this.webDevelopment = webDevelopment;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Student getStudent() {
        return student;
    }
    
    public void setStudent(Student student) {
        this.student = student;
    }
    
    public Double getComputerScience() {
        return computerScience;
    }
    
    public void setComputerScience(Double computerScience) {
        this.computerScience = computerScience;
    }
    
    public Double getComputerNetworks() {
        return computerNetworks;
    }
    
    public void setComputerNetworks(Double computerNetworks) {
        this.computerNetworks = computerNetworks;
    }
    
    public Double getImAndIs() {
        return imAndIs;
    }
    
    public void setImAndIs(Double imAndIs) {
        this.imAndIs = imAndIs;
    }
    
    public Double getVisualApplicationProgramming() {
        return visualApplicationProgramming;
    }
    
    public void setVisualApplicationProgramming(Double visualApplicationProgramming) {
        this.visualApplicationProgramming = visualApplicationProgramming;
    }
    
    public Double getWebDevelopment() {
        return webDevelopment;
    }
    
    public void setWebDevelopment(Double webDevelopment) {
        this.webDevelopment = webDevelopment;
    }
}

