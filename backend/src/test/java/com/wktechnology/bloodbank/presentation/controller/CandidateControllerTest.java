package com.wktechnology.bloodbank.presentation.controller;

import com.wktechnology.bloodbank.application.service.CandidateService;
import com.wktechnology.bloodbank.domain.dto.CandidateDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for CandidateController.
 */
@DisplayName("Candidate Controller Tests")
@ExtendWith(MockitoExtension.class)
class CandidateControllerTest {

    @Mock
    private CandidateService candidateService;

    @InjectMocks
    private CandidateController candidateController;

    private CandidateDTO mockCandidateDTO;

    @BeforeEach
    void setUp() {
        mockCandidateDTO = CandidateDTO.builder()
                .id(1L)
                .nome("Test User")
                .cpf("123.456.789-00")
                .rg("12.345.678-9")
                .dataNasc(LocalDate.of(1990, 5, 15))
                .sexo("Masculino")
                .mae("Jane Doe")
                .pai("James Doe")
                .email("test@example.com")
                .cep("12345-678")
                .endereco("Rua Test")
                .numero(123)
                .bairro("Bairro Test")
                .cidade("Cidade Test")
                .estado("SP")
                .telefoneFixo("(11) 1234-5678")
                .celular("(11) 98765-4321")
                .altura(1.80)
                .peso(80.0)
                .tipoSanguineo("O+")
                .build();
    }

    @Test
    @DisplayName("Should get all candidates")
    void testGetAllCandidates() {
        // Given
        List<CandidateDTO> candidates = Arrays.asList(mockCandidateDTO);
        when(candidateService.getAllCandidates()).thenReturn(candidates);

        // When
        ResponseEntity<List<CandidateDTO>> response = candidateController.getAllCandidates();

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().size());
        verify(candidateService, times(1)).getAllCandidates();
    }

    @Test
    @DisplayName("Should get candidate by ID")
    void testGetCandidateById() {
        // Given
        when(candidateService.getCandidateById(1L)).thenReturn(mockCandidateDTO);

        // When
        ResponseEntity<CandidateDTO> response = candidateController.getCandidateById(1L);

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Test User", response.getBody().getNome());
        verify(candidateService, times(1)).getCandidateById(1L);
    }

    @Test
    @DisplayName("Should return 404 when candidate not found by ID")
    void testGetCandidateByIdNotFound() {
        // Given
        when(candidateService.getCandidateById(999L)).thenReturn(null);

        // When
        ResponseEntity<CandidateDTO> response = candidateController.getCandidateById(999L);

        // Then
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    @DisplayName("Should get candidate by CPF")
    void testGetCandidateByCpf() {
        // Given
        when(candidateService.getCandidateByCpf("123.456.789-00")).thenReturn(mockCandidateDTO);

        // When
        ResponseEntity<CandidateDTO> response = candidateController.getCandidateByCpf("123.456.789-00");

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Test User", response.getBody().getNome());
        verify(candidateService, times(1)).getCandidateByCpf("123.456.789-00");
    }

    @Test
    @DisplayName("Should return 404 when candidate not found by CPF")
    void testGetCandidateByCpfNotFound() {
        // Given
        when(candidateService.getCandidateByCpf("999.999.999-99")).thenReturn(null);

        // When
        ResponseEntity<CandidateDTO> response = candidateController.getCandidateByCpf("999.999.999-99");

        // Then
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    @DisplayName("Should create new candidate")
    void testCreateCandidate() {
        // Given
        when(candidateService.createCandidate(any(CandidateDTO.class))).thenReturn(mockCandidateDTO);

        // When
        ResponseEntity<CandidateDTO> response = candidateController.createCandidate(mockCandidateDTO);

        // Then
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals("Test User", response.getBody().getNome());
        verify(candidateService, times(1)).createCandidate(any(CandidateDTO.class));
    }

    @Test
    @DisplayName("Should update existing candidate")
    void testUpdateCandidate() {
        // Given
        when(candidateService.updateCandidate(1L, mockCandidateDTO)).thenReturn(mockCandidateDTO);

        // When
        ResponseEntity<CandidateDTO> response = candidateController.updateCandidate(1L, mockCandidateDTO);

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Test User", response.getBody().getNome());
        verify(candidateService, times(1)).updateCandidate(1L, mockCandidateDTO);
    }

    @Test
    @DisplayName("Should return 404 when updating non-existent candidate")
    void testUpdateCandidateNotFound() {
        // Given
        when(candidateService.updateCandidate(999L, mockCandidateDTO)).thenReturn(null);

        // When
        ResponseEntity<CandidateDTO> response = candidateController.updateCandidate(999L, mockCandidateDTO);

        // Then
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    @DisplayName("Should delete candidate")
    void testDeleteCandidate() {
        // When
        ResponseEntity<Void> response = candidateController.deleteCandidate(1L);

        // Then
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(candidateService, times(1)).deleteCandidate(1L);
    }
}
