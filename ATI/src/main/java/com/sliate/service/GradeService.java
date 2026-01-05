package com.sliate.service;

import org.springframework.stereotype.Service;

@Service
public class GradeService {
    
    private static final int CREDITS_PER_SUBJECT = 3;
    private static final int TOTAL_CREDITS = 15; // 5 subjects * 3 credits
    
    public String calculateGrade(double marks) {
        if (marks >= 85 && marks <= 100) {
            return "A+";
        } else if (marks >= 80 && marks < 85) {
            return "A";
        } else if (marks >= 75 && marks < 80) {
            return "A-";
        } else if (marks >= 70 && marks < 75) {
            return "B+";
        } else if (marks >= 65 && marks < 70) {
            return "B";
        } else if (marks >= 60 && marks < 65) {
            return "B-";
        } else if (marks >= 55 && marks < 60) {
            return "C+";
        } else if (marks >= 50 && marks < 55) {
            return "C";
        } else if (marks >= 45 && marks < 50) {
            return "C-";
        } else if (marks >= 40 && marks < 45) {
            return "D";
        } else {
            return "F";
        }
    }
    
    public double getGradePoint(String grade) {
        switch (grade) {
            case "A+": return 4.0;
            case "A": return 4.0;
            case "A-": return 3.7;
            case "B+": return 3.3;
            case "B": return 3.0;
            case "B-": return 2.7;
            case "C+": return 2.3;
            case "C": return 2.0;
            case "C-": return 1.7;
            case "D": return 1.0;
            case "F": return 0.0;
            default: return 0.0;
        }
    }
    
    public double calculateGPA(double cs, double cn, double imis, double vap, double wd) {
        double totalPoints = 0.0;
        
        totalPoints += getGradePoint(calculateGrade(cs)) * CREDITS_PER_SUBJECT;
        totalPoints += getGradePoint(calculateGrade(cn)) * CREDITS_PER_SUBJECT;
        totalPoints += getGradePoint(calculateGrade(imis)) * CREDITS_PER_SUBJECT;
        totalPoints += getGradePoint(calculateGrade(vap)) * CREDITS_PER_SUBJECT;
        totalPoints += getGradePoint(calculateGrade(wd)) * CREDITS_PER_SUBJECT;
        
        return totalPoints / TOTAL_CREDITS;
    }
    
    public String getGradeColor(String grade) {
        switch (grade) {
            case "A+":
            case "A":
            case "A-":
                return "bg-green-100 text-green-800";
            case "B+":
            case "B":
            case "B-":
                return "bg-blue-100 text-blue-800";
            case "C+":
            case "C":
            case "C-":
                return "bg-yellow-100 text-yellow-800";
            case "D":
                return "bg-orange-100 text-orange-800";
            case "F":
                return "bg-red-100 text-red-800";
            default:
                return "bg-gray-100 text-gray-800";
        }
    }
}

