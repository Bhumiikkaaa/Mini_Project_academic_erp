package com.erp.backend.repository;

import com.erp.backend.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Integer> {

    Optional<Student> findByEmailIgnoreCase(String email);

    List<Student> findByDomainIdOrderByRollNumber(Integer domainId);

    List<Student> findAllByOrderByRollNumber();
}
