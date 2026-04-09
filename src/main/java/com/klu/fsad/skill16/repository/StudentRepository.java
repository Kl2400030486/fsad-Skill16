package com.klu.fsad.skill16.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.fsad.skill16.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}