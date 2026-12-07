package com.erp.backend.dto;

import java.util.List;

public record StudentSpecialisationDto(Integer studentId,
                                       String rollNumber,
                                       String name,
                                       String email,
                                       Integer domainId,
                                       String domain,
                                       List<SpecialisationCreditDto> creditBreakdown,
                                       List<String> specialisations) {
}
