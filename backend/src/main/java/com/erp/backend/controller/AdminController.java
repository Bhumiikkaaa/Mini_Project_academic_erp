package com.erp.backend.controller;

import com.erp.backend.dto.OptionDto;
import com.erp.backend.dto.StudentSpecialisationDto;
import com.erp.backend.service.SpecialisationService;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// only users with ROLE_ADMIN reach here (see SecurityConfig)
@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@Validated
public class AdminController {

    private final SpecialisationService specialisationService;

    @GetMapping("/domains")
    public List<OptionDto> domains() {
        return specialisationService.getDomains();
    }

    @GetMapping("/specialisations")
    public List<OptionDto> specialisations() {
        return specialisationService.getSpecialisations();
    }

    // e.g. /api/admin/students/specialisations?domainId=1&specialisationId=2&onlySpecialised=true
    @GetMapping("/students/specialisations")
    public List<StudentSpecialisationDto> studentSpecialisations(
            @RequestParam(required = false) @Positive Integer domainId,
            @RequestParam(required = false) @Positive Integer specialisationId,
            @RequestParam(defaultValue = "false") boolean onlySpecialised) {
        return specialisationService.getStudentSpecialisations(domainId, specialisationId, onlySpecialised);
    }

    @GetMapping("/students/{studentId}/specialisation")
    public StudentSpecialisationDto studentSpecialisation(@PathVariable @Positive Integer studentId) {
        return specialisationService.getForStudent(studentId);
    }
}
