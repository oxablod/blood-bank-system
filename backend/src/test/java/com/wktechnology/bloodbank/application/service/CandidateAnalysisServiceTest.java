package com.wktechnology.bloodbank.application.service;

import com.wktechnology.bloodbank.domain.dto.AnalysisResponseDTO;
import com.wktechnology.bloodbank.domain.entity.Candidate;
import com.wktechnology.bloodbank.infrastructure.repository.CandidateRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

/**
 * Unit tests for CandidateAnalysisService.
 */
@DisplayName("Candidate Analysis Service Tests")
@ExtendWith(MockitoExtension.class)
class CandidateAnalysisServiceTest {

    @Mock
    private CandidateRepository candidateRepository;

    @InjectMocks
    private CandidateAnalysisService analysisService;

    private List<Candidate> mockCandidates;

    @BeforeEach
    void setUp() {
        mockCandidates = Arrays.asList(
                Candidate.builder()
                        .id(1L)
                        .nome("Candidate 1")
                        .cpf("111.111.111-11")
                        .rg("11.111.111-1")
                        .dataNasc(LocalDate.of(1990, 5, 15))
                        .sexo("Masculino")
                        .mae("Mae 1")
                        .pai("Pai 1")
                        .email("cand1@test.com")
                        .cep("12345-678")
                        .endereco("Rua 1")
                        .numero(1)
                        .bairro("Bairro 1")
                        .cidade("Cidade 1")
                        .estado("SP")
                        .telefoneFixo("(11) 1111-1111")
                        .celular("(11) 91111-1111")
                        .altura(1.80)
                        .peso(80.0)
                        .tipoSanguineo("O+")
                        .build(),
                Candidate.builder()
                        .id(2L)
                        .nome("Candidate 2")
                        .cpf("222.222.222-22")
                        .rg("22.222.222-2")
                        .dataNasc(LocalDate.of(1995, 3, 20))
                        .sexo("Feminino")
                        .mae("Mae 2")
                        .pai("Pai 2")
                        .email("cand2@test.com")
                        .cep("12345-679")
                        .endereco("Rua 2")
                        .numero(2)
                        .bairro("Bairro 2")
                        .cidade("Cidade 2")
                        .estado("RJ")
                        .telefoneFixo("(21) 2222-2222")
                        .celular("(21) 92222-2222")
                        .altura(1.65)
                        .peso(65.0)
                        .tipoSanguineo("A+")
                        .build(),
                Candidate.builder()
                        .id(3L)
                        .nome("Candidate 3")
                        .cpf("333.333.333-33")
                        .rg("33.333.333-3")
                        .dataNasc(LocalDate.of(1985, 7, 10))
                        .sexo("Masculino")
                        .mae("Mae 3")
                        .pai("Pai 3")
                        .email("cand3@test.com")
                        .cep("12345-680")
                        .endereco("Rua 3")
                        .numero(3)
                        .bairro("Bairro 3")
                        .cidade("Cidade 3")
                        .estado("SP")
                        .telefoneFixo("(11) 3333-3333")
                        .celular("(11) 93333-3333")
                        .altura(1.75)
                        .peso(100.0) // Obese
                        .tipoSanguineo("B+")
                        .build()
        );
    }

    @Test
    @DisplayName("Should get candidates by state")
    void testGetCandidatesByState() {
        // Given
        when(candidateRepository.findAllDistinctEstados()).thenReturn(Arrays.asList("SP", "RJ"));
        when(candidateRepository.countByEstado("SP")).thenReturn(2L);
        when(candidateRepository.countByEstado("RJ")).thenReturn(1L);

        // When
        Map<String, Long> result = analysisService.getCandidatesByState();

        // Then
        assertEquals(2, result.size());
        assertEquals(2L, result.get("SP"));
        assertEquals(1L, result.get("RJ"));
    }

    @Test
    @DisplayName("Should calculate average BMI by age range")
    void testGetAverageBMIByAgeRange() {
        // Given
        when(candidateRepository.findAll()).thenReturn(mockCandidates);

        // When
        Map<String, Double> result = analysisService.getAverageBMIByAgeRange();

        // Then
        assertNotNull(result);
        assertTrue(result.size() > 0);
        assertTrue(result.values().stream().allMatch(bmi -> bmi > 0));
    }

    @Test
    @DisplayName("Should calculate obesity percentage by gender")
    void testGetObesityPercentageByGender() {
        // Given
        when(candidateRepository.findAll()).thenReturn(mockCandidates);

        // When
        Map<String, Double> result = analysisService.getObesityPercentageByGender();

        // Then
        assertNotNull(result);
        assertTrue(result.containsKey("Masculino"));
        assertTrue(result.containsKey("Feminino"));
        assertTrue(result.get("Masculino") >= 0 && result.get("Masculino") <= 100);
        assertTrue(result.get("Feminino") >= 0 && result.get("Feminino") <= 100);
    }

    @Test
    @DisplayName("Should calculate average age by blood type")
    void testGetAverageAgeByBloodType() {
        // Given
        when(candidateRepository.findAll()).thenReturn(mockCandidates);

        // When
        Map<String, Double> result = analysisService.getAverageAgeByBloodType();

        // Then
        assertNotNull(result);
        assertTrue(result.size() > 0);
        assertTrue(result.containsKey("O+"));
        assertTrue(result.containsKey("A+"));
        assertTrue(result.containsKey("B+"));
    }

    @Test
    @DisplayName("Should get possible donors by blood type")
    void testGetPossibleDonorsByBloodType() {
        // Given
        when(candidateRepository.findAll()).thenReturn(mockCandidates);

        // When
        Map<String, Long> result = analysisService.getPossibleDonorsByBloodType();

        // Then
        assertNotNull(result);
        assertTrue(result.size() > 0);
        assertTrue(result.values().stream().allMatch(count -> count >= 0));
    }

    @Test
    @DisplayName("Should get complete analysis")
    void testGetCompleteAnalysis() {
        // Given
        when(candidateRepository.findAll()).thenReturn(mockCandidates);
        when(candidateRepository.findAllDistinctEstados()).thenReturn(Arrays.asList("SP", "RJ"));
        when(candidateRepository.countByEstado("SP")).thenReturn(2L);
        when(candidateRepository.countByEstado("RJ")).thenReturn(1L);

        // When
        AnalysisResponseDTO result = analysisService.getCompleteAnalysis();

        // Then
        assertNotNull(result);
        assertNotNull(result.getCandidatesByState());
        assertNotNull(result.getAverageBMIByAgeRange());
        assertNotNull(result.getObesePercentageMale());
        assertNotNull(result.getObesePercentageFemale());
        assertNotNull(result.getAverageAgeByBloodType());
        assertNotNull(result.getPossibleDonorsByBloodType());
    }

    @Test
    @DisplayName("Should handle empty candidate list")
    void testEmptyCandidateList() {
        // Given
        when(candidateRepository.findAllDistinctEstados()).thenReturn(Arrays.asList());

        // When
        Map<String, Long> result = analysisService.getCandidatesByState();

        // Then
        assertTrue(result.isEmpty());
    }
}
