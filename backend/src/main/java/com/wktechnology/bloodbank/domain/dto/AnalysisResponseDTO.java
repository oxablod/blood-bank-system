package com.wktechnology.bloodbank.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnalysisResponseDTO {

    private Map<String, Long> candidatesByState;
    private Map<String, Double> averageIMCByAgeRange;
    private Double obesePercentageMale;
    private Double obesePercentageFemale;
    private Map<String, Double> averageAgeByBloodType;

    // continua igual (map por RECEPTOR)
    private Map<String, Long> possibleDonorsByBloodType;

    // NOVO: total real de doadores elegíveis (únicos)
    private Long totalEligibleDonors;
}
