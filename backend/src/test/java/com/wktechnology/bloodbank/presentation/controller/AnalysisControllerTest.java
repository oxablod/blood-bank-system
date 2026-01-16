package com.wktechnology.bloodbank.presentation.controller;

import com.wktechnology.bloodbank.application.service.CandidateAnalysisService;
import com.wktechnology.bloodbank.domain.dto.AnalysisResponseDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

/**
 * Unit tests for AnalysisController.
 */
@DisplayName("Analysis Controller Tests")
@ExtendWith(MockitoExtension.class)
class AnalysisControllerTest {

    @Mock
    private CandidateAnalysisService analysisService;

    @InjectMocks
    private AnalysisController analysisController;

    private AnalysisResponseDTO mockAnalysisResponse;

    @BeforeEach
    void setUp() {
        Map<String, Long> candidatesByState = new HashMap<>();
        candidatesByState.put("SP", 100L);
        candidatesByState.put("RJ", 50L);

        Map<String, Double> averageIMCByAgeRange = new HashMap<>();
        averageIMCByAgeRange.put("20 - 30", 24.5);
        averageIMCByAgeRange.put("30 - 40", 25.8);

        Map<String, Double> averageAgeByBloodType = new HashMap<>();
        averageAgeByBloodType.put("O+", 35.2);
        averageAgeByBloodType.put("A+", 38.5);

        Map<String, Long> possibleDonorsByBloodType = new HashMap<>();
        possibleDonorsByBloodType.put("O+", 150L);
        possibleDonorsByBloodType.put("A+", 120L);

        mockAnalysisResponse = AnalysisResponseDTO.builder()
                .candidatesByState(candidatesByState)
                .averageIMCByAgeRange(averageIMCByAgeRange)
                .obesePercentageMale(15.5)
                .obesePercentageFemale(12.3)
                .averageAgeByBloodType(averageAgeByBloodType)
                .possibleDonorsByBloodType(possibleDonorsByBloodType)
                .build();
    }

    @Test
    @DisplayName("Should get complete analysis")
    void testGetCompleteAnalysis() {
        // Given
        when(analysisService.getCompleteAnalysis()).thenReturn(mockAnalysisResponse);

        // When
        ResponseEntity<AnalysisResponseDTO> response = analysisController.getCompleteAnalysis();

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().getCandidatesByState().size());
        assertEquals(2, response.getBody().getAverageIMCByAgeRange().size());
    }

    @Test
    @DisplayName("Should get candidates by state")
    void testGetCandidatesByState() {
        // Given
        Map<String, Long> expectedData = new HashMap<>();
        expectedData.put("SP", 100L);
        expectedData.put("RJ", 50L);
        when(analysisService.getCandidatesByState()).thenReturn(expectedData);

        // When
        ResponseEntity<?> response = analysisController.getCandidatesByState();

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
    }

    @Test
    @DisplayName("Should get average IMC by age range")
    void testGetAverageIMCByAgeRange() {
        // Given
        Map<String, Double> expectedData = new HashMap<>();
        expectedData.put("20 - 30", 24.5);
        when(analysisService.getAverageIMCByAgeRange()).thenReturn(expectedData);

        // When
        ResponseEntity<?> response = analysisController.getAverageIMCByAgeRange();

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
    }

    @Test
    @DisplayName("Should get obesity percentage by gender")
    void testGetObesityPercentageByGender() {
        // Given
        Map<String, Double> expectedData = new HashMap<>();
        expectedData.put("Masculino", 15.5);
        expectedData.put("Feminino", 12.3);
        when(analysisService.getObesityPercentageByGender()).thenReturn(expectedData);

        // When
        ResponseEntity<?> response = analysisController.getObesityPercentageByGender();

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
    }

    @Test
    @DisplayName("Should get average age by blood type")
    void testGetAverageAgeByBloodType() {
        // Given
        Map<String, Double> expectedData = new HashMap<>();
        expectedData.put("O+", 35.2);
        when(analysisService.getAverageAgeByBloodType()).thenReturn(expectedData);

        // When
        ResponseEntity<?> response = analysisController.getAverageAgeByBloodType();

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
    }

    @Test
    @DisplayName("Should get possible donors by blood type")
    void testGetPossibleDonorsByBloodType() {
        // Given
        Map<String, Long> expectedData = new HashMap<>();
        expectedData.put("O+", 150L);
        when(analysisService.getPossibleDonorsByBloodType()).thenReturn(expectedData);

        // When
        ResponseEntity<?> response = analysisController.getPossibleDonorsByBloodType();

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
    }
}
