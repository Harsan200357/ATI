package com.sliate.repository;

import com.sliate.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByRegistrationNumber(String registrationNumber);
    boolean existsByRegistrationNumber(String registrationNumber);
    
    @Query("SELECT s FROM Student s WHERE s.name LIKE %:search% OR s.registrationNumber LIKE %:search%")
    List<Student> searchByNameOrRegistrationNumber(@Param("search") String search);
}

