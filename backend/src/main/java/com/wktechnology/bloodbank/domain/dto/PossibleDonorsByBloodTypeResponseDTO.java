package com.wktechnology.bloodbank.domain.dto;

import lombok.Builder;
import java.util.Map;

@Builder
public record PossibleDonorsByBloodTypeResponseDTO(
        long totalEligibleDonors,
        Map<String, Long> possibleDonorsByReceptorBloodType
) {}
