package com.erp.backend.dto;

// one row of the credits query: (student, specialisation, total credits)
public record CreditRow(Integer studentId,
                        Integer specialisationId,
                        String specialisationName,
                        Integer creditsRequired,
                        Long credits) {
}
