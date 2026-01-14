package com.wktechnology.bloodbank.presentation.controller;

import com.wktechnology.bloodbank.application.service.CandidateAnalysisService;
import com.wktechnology.bloodbank.domain.dto.AnalysisResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST Controller for candidate analysis endpoints.
 * Provides analysis data on blood bank candidates.
 */
@RestController
@RequestMapping("/api/v1/analysis")
@RequiredArgsConstructor
public class AnalysisController {

    private final CandidateAnalysisService analysisService;

    /**
     * Get complete analysis of all candidates.
     *
     * @return AnalysisResponseDTO with all analysis data
     */
    @GetMapping("/complete")
    public ResponseEntity<AnalysisResponseDTO> getCompleteAnalysis() {
        AnalysisResponseDTO analysis = analysisService.getCompleteAnalysis();
        return ResponseEntity.ok(analysis);
    }

    /**
     * Get candidates count by state.
     *
     * @return map with state as key and candidate count as value
     */
    @GetMapping("/candidates-by-state")
    public ResponseEntity<?> getCandidatesByState() {
        return ResponseEntity.ok(analysisService.getCandidatesByState());
    }

    /**
     * Get average BMI by age range.
     *
     * @return map with age range as key and average BMI as value
     */
    @GetMapping("/average-bmi-by-age")
    public ResponseEntity<?> getAverageBMIByAgeRange() {
        return ResponseEntity.ok(analysisService.getAverageBMIByAgeRange());
    }

    /**
     * Get obesity percentage by gender.
     *
     * @return map with gender as key and obesity percentage as value
     */
    @GetMapping("/obesity-by-gender")
    public ResponseEntity<?> getObesityPercentageByGender() {
        return ResponseEntity.ok(analysisService.getObesityPercentageByGender());
    }

    /**
     * Get average age by blood type.
     *
     * @return map with blood type as key and average age as value
     */
    @GetMapping("/average-age-by-blood-type")
    public ResponseEntity<?> getAverageAgeByBloodType() {
        return ResponseEntity.ok(analysisService.getAverageAgeByBloodType());
    }

    /**
     * Get possible donors by blood type.
     *
     * @return map with blood type as key and possible donor count as value
     */
    @GetMapping("/possible-donors-by-blood-type")
    public ResponseEntity<?> getPossibleDonorsByBloodType() {
        return ResponseEntity.ok(analysisService.getPossibleDonorsByBloodType());
    }
}
