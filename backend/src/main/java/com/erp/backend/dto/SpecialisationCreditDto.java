package com.erp.backend.dto;

public record SpecialisationCreditDto(Integer specialisationId,
                                      String specialisationName,
                                      long credits,
                                      int creditsRequired,
                                      boolean achieved) {
}
