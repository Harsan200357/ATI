package com.sliate.repository;

import com.sliate.model.Marks;
import com.sliate.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MarksRepository extends JpaRepository<Marks, Long> {
    Optional<Marks> findByStudent(Student student);
    boolean existsByStudent(Student student);
}

