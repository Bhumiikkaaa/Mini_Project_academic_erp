package com.erp.backend.controller;

import com.erp.backend.dto.StudentSpecialisationDto;
import com.erp.backend.service.SpecialisationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// only users with ROLE_STUDENT reach here; a student can only see their own data
@RestController
@RequestMapping("/api/student")
@RequiredArgsConstructor
public class StudentController {

    private final SpecialisationService specialisationService;

    @GetMapping("/specialisation")
    public StudentSpecialisationDto mySpecialisation(@AuthenticationPrincipal Jwt jwt) {
        return specialisationService.getForEmail(jwt.getClaimAsString("email"));
    }
}
