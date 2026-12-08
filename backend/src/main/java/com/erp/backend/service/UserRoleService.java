package com.erp.backend.service;

import com.erp.backend.repository.EmployeeRepository;
import com.erp.backend.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Decides the role of a logged-in Google user by looking up their email.
 *  - employee of the Admin department -> ADMIN
 *  - student                          -> STUDENT (normal user)
 *  - anyone else                      -> no role
 */
@Service
@RequiredArgsConstructor
public class UserRoleService {

    public static final String ADMIN = "ADMIN";
    public static final String STUDENT = "STUDENT";
    private static final String ADMIN_DEPARTMENT = "Admin";

    private final EmployeeRepository employeeRepository;
    private final StudentRepository studentRepository;

    public Optional<String> findRole(String email) {
        if (email == null) {
            return Optional.empty();
        }
        boolean isAdmin = employeeRepository.findByEmailIgnoreCase(email)
                .map(e -> ADMIN_DEPARTMENT.equalsIgnoreCase(e.getDepartment().getName()))
                .orElse(false);
        if (isAdmin) {
            return Optional.of(ADMIN);
        }
        if (studentRepository.findByEmailIgnoreCase(email).isPresent()) {
            return Optional.of(STUDENT);
        }
        return Optional.empty();
    }
}
