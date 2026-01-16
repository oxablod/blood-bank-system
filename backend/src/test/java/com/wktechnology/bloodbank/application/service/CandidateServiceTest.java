package com.wktechnology.bloodbank.application.service;

import com.wktechnology.bloodbank.domain.dto.CandidateDTO;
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
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for CandidateService.
 */
@DisplayName("Candidate Service Tests")
@ExtendWith(MockitoExtension.class)
class CandidateServiceTest {

    @Mock
    private CandidateRepository candidateRepository;

    @InjectMocks
    private CandidateService candidateService;

    private Candidate mockCandidate;
    private CandidateDTO mockCandidateDTO;

    @BeforeEach
    void setUp() {
        mockCandidate = Candidate.builder()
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
        List<Candidate> candidates = Arrays.asList(mockCandidate);
        when(candidateRepository.findAll()).thenReturn(candidates);

        // When
        List<CandidateDTO> result = candidateService.getAllCandidates();

        // Then
        assertEquals(1, result.size());
        assertEquals("Test User", result.get(0).getNome());
        verify(candidateRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Should get candidate by ID")
    void testGetCandidateById() {
        // Given
        when(candidateRepository.findById(1L)).thenReturn(Optional.of(mockCandidate));

        // When
        CandidateDTO result = candidateService.getCandidateById(1L);

        // Then
        assertNotNull(result);
        assertEquals("Test User", result.getNome());
        verify(candidateRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Should return null when candidate not found by ID")
    void testGetCandidateByIdNotFound() {
        // Given
        when(candidateRepository.findById(999L)).thenReturn(Optional.empty());

        // When
        CandidateDTO result = candidateService.getCandidateById(999L);

        // Then
        assertNull(result);
    }

    @Test
    @DisplayName("Should get candidate by CPF")
    void testGetCandidateByCpf() {
        // Given
        when(candidateRepository.findByCpf("123.456.789-00")).thenReturn(Optional.of(mockCandidate));

        // When
        CandidateDTO result = candidateService.getCandidateByCpf("123.456.789-00");

        // Then
        assertNotNull(result);
        assertEquals("Test User", result.getNome());
        verify(candidateRepository, times(1)).findByCpf("123.456.789-00");
    }

    @Test
    @DisplayName("Should return null when candidate not found by CPF")
    void testGetCandidateByCpfNotFound() {
        // Given
        when(candidateRepository.findByCpf("999.999.999-99")).thenReturn(Optional.empty());

        // When
        CandidateDTO result = candidateService.getCandidateByCpf("999.999.999-99");

        // Then
        assertNull(result);
    }

    @Test
    @DisplayName("Should create new candidate")
    void testCreateCandidate() {
        // Given
        when(candidateRepository.save(any(Candidate.class))).thenReturn(mockCandidate);

        // When
        CandidateDTO result = candidateService.createCandidate(mockCandidateDTO);

        // Then
        assertNotNull(result);
        assertEquals("Test User", result.getNome());
        verify(candidateRepository, times(1)).save(any(Candidate.class));
    }

    @Test
    @DisplayName("Should update existing candidate")
    void testUpdateCandidate() {
        // Given
        CandidateDTO updateDTO = CandidateDTO.builder()
                .nome("Updated User")
                .cpf("123.456.789-00")
                .rg("12.345.678-9")
                .dataNasc(LocalDate.of(1990, 5, 15))
                .sexo("Masculino")
                .mae("Jane Doe")
                .pai("James Doe")
                .email("updated@example.com")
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

        when(candidateRepository.findById(1L)).thenReturn(Optional.of(mockCandidate));
        when(candidateRepository.save(any(Candidate.class))).thenReturn(mockCandidate);

        // When
        CandidateDTO result = candidateService.updateCandidate(1L, updateDTO);

        // Then
        assertNotNull(result);
        verify(candidateRepository, times(1)).findById(1L);
        verify(candidateRepository, times(1)).save(any(Candidate.class));
    }

    @Test
    @DisplayName("Should return null when updating non-existent candidate")
    void testUpdateCandidateNotFound() {
        // Given
        when(candidateRepository.findById(999L)).thenReturn(Optional.empty());

        // When
        CandidateDTO result = candidateService.updateCandidate(999L, mockCandidateDTO);

        // Then
        assertNull(result);
    }

    @Test
    @DisplayName("Should delete candidate")
    void testDeleteCandidate() {
        // When
        candidateService.deleteCandidate(1L);

        // Then
        verify(candidateRepository, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("Should convert candidate to DTO with calculated fields")
    void testConversionToDTOWithCalculatedFields() {
        // Given
        when(candidateRepository.findById(1L)).thenReturn(Optional.of(mockCandidate));

        // When
        CandidateDTO result = candidateService.getCandidateById(1L);

        // Then
        assertNotNull(result);
        assertNotNull(result.getImc());
        assertNotNull(result.getAge());
        assertNotNull(result.getIsObese());
        assertNotNull(result.getIsEligibleToDonate());
    }
}
