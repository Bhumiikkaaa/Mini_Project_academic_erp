package com.erp.backend.service;

import com.erp.backend.dto.CreditRow;
import com.erp.backend.dto.OptionDto;
import com.erp.backend.dto.SpecialisationCreditDto;
import com.erp.backend.dto.StudentSpecialisationDto;
import com.erp.backend.entity.Student;
import com.erp.backend.exception.ResourceNotFoundException;
import com.erp.backend.repository.DomainRepository;
import com.erp.backend.repository.SpecialisationRepository;
import com.erp.backend.repository.StudentCourseRepository;
import com.erp.backend.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Use case 5.2 - Compute Student Specialisation.
 * A student has a specialisation if the credits of their selected courses
 * in that specialisation add up to MORE than credits_required (20).
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SpecialisationService {

    private final StudentRepository studentRepository;
    private final DomainRepository domainRepository;
    private final SpecialisationRepository specialisationRepository;
    private final StudentCourseRepository studentCourseRepository;

    public List<StudentSpecialisationDto> getStudentSpecialisations(Integer domainId,
                                                                    Integer specialisationId,
                                                                    boolean onlySpecialised) {
        if (domainId != null && !domainRepository.existsById(domainId)) {
            throw new ResourceNotFoundException("Domain with id " + domainId + " does not exist");
        }
        if (specialisationId != null && !specialisationRepository.existsById(specialisationId)) {
            throw new ResourceNotFoundException("Specialisation with id " + specialisationId + " does not exist");
        }

        List<Student> students = (domainId == null)
                ? studentRepository.findAllByOrderByRollNumber()
                : studentRepository.findByDomainIdOrderByRollNumber(domainId);

        Map<Integer, List<CreditRow>> creditsByStudent = getCreditsByStudent();

        return students.stream()
                .map(s -> toDto(s, creditsByStudent.getOrDefault(s.getId(), List.of())))
                .filter(dto -> !onlySpecialised || !dto.specialisations().isEmpty())
                .filter(dto -> specialisationId == null || hasSpecialisation(dto, specialisationId))
                .toList();
    }

    public StudentSpecialisationDto getForStudent(Integer studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student with id " + studentId + " does not exist"));
        return toDto(student, getCreditsByStudent().getOrDefault(student.getId(), List.of()));
    }

    public StudentSpecialisationDto getForEmail(String email) {
        Student student = studentRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new ResourceNotFoundException("No student found with email " + email));
        return toDto(student, getCreditsByStudent().getOrDefault(student.getId(), List.of()));
    }

    public List<OptionDto> getDomains() {
        return domainRepository.findAll().stream()
                .map(d -> new OptionDto(d.getId(), d.getProgram() + " (" + d.getBatch() + ")"))
                .toList();
    }

    public List<OptionDto> getSpecialisations() {
        return specialisationRepository.findAll().stream()
                .map(s -> new OptionDto(s.getId(), s.getName()))
                .toList();
    }

    // ---------- helpers ----------

    private Map<Integer, List<CreditRow>> getCreditsByStudent() {
        return studentCourseRepository.findCreditsPerSpecialisation().stream()
                .collect(Collectors.groupingBy(CreditRow::studentId));
    }

    private StudentSpecialisationDto toDto(Student student, List<CreditRow> rows) {
        List<SpecialisationCreditDto> breakdown = rows.stream()
                .map(r -> new SpecialisationCreditDto(
                        r.specialisationId(),
                        r.specialisationName(),
                        r.credits(),
                        r.creditsRequired(),
                        r.credits() > r.creditsRequired()))   // the 5.2 rule
                .sorted(Comparator.comparingLong(SpecialisationCreditDto::credits).reversed())
                .toList();

        List<String> achieved = breakdown.stream()
                .filter(SpecialisationCreditDto::achieved)
                .map(SpecialisationCreditDto::specialisationName)
                .toList();

        return new StudentSpecialisationDto(
                student.getId(),
                student.getRollNumber(),
                student.getFullName(),
                student.getEmail(),
                student.getDomain().getId(),
                student.getDomain().getProgram(),
                breakdown,
                achieved);
    }

    private boolean hasSpecialisation(StudentSpecialisationDto dto, Integer specialisationId) {
        return dto.creditBreakdown().stream()
                .anyMatch(c -> c.achieved() && c.specialisationId().equals(specialisationId));
    }
}
