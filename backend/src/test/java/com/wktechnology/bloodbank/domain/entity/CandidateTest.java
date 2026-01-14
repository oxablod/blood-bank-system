package com.wktechnology.bloodbank.domain.entity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Candidate entity.
 */
@DisplayName("Candidate Entity Tests")
class CandidateTest {

    private Candidate candidate;

    @BeforeEach
    void setUp() {
        candidate = Candidate.builder()
                .id(1L)
                .nome("John Doe")
                .cpf("123.456.789-00")
                .rg("12.345.678-9")
                .dataNasc(LocalDate.of(1990, 5, 15))
                .sexo("Masculino")
                .mae("Jane Doe")
                .pai("James Doe")
                .email("john@example.com")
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
    @DisplayName("Should calculate BMI correctly")
    void testCalculateBMI() {
        // Given
        candidate.setAltura(1.80);
        candidate.setPeso(80.0);

        // When
        Double bmi = candidate.calculateBMI();

        // Then
        assertEquals(24.69, Math.round(bmi * 100.0) / 100.0);
    }

    @Test
    @DisplayName("Should return 0 BMI when height is null")
    void testCalculateBMIWithNullHeight() {
        // Given
        candidate.setAltura(null);
        candidate.setPeso(80.0);

        // When
        Double bmi = candidate.calculateBMI();

        // Then
        assertEquals(0.0, bmi);
    }

    @Test
    @DisplayName("Should return 0 BMI when weight is null")
    void testCalculateBMIWithNullWeight() {
        // Given
        candidate.setAltura(1.80);
        candidate.setPeso(null);

        // When
        Double bmi = candidate.calculateBMI();

        // Then
        assertEquals(0.0, bmi);
    }

    @Test
    @DisplayName("Should identify obese candidate correctly")
    void testIsObeseTrue() {
        // Given
        candidate.setAltura(1.70);
        candidate.setPeso(100.0); // BMI > 30

        // When
        Boolean isObese = candidate.isObese();

        // Then
        assertTrue(isObese);
    }

    @Test
    @DisplayName("Should identify non-obese candidate correctly")
    void testIsObeseFalse() {
        // Given
        candidate.setAltura(1.80);
        candidate.setPeso(80.0); // BMI < 30

        // When
        Boolean isObese = candidate.isObese();

        // Then
        assertFalse(isObese);
    }

    @Test
    @DisplayName("Should calculate age correctly")
    void testCalculateAge() {
        // Given
        candidate.setDataNasc(LocalDate.of(1990, 5, 15));

        // When
        Integer age = candidate.calculateAge();

        // Then
        assertTrue(age >= 33 && age <= 35); // Allow for current date variation
    }

    @Test
    @DisplayName("Should return 0 age when birth date is null")
    void testCalculateAgeWithNullBirthDate() {
        // Given
        candidate.setDataNasc(null);

        // When
        Integer age = candidate.calculateAge();

        // Then
        assertEquals(0, age);
    }

    @Test
    @DisplayName("Should identify eligible donor correctly")
    void testIsEligibleToDonateTrue() {
        // Given
        candidate.setDataNasc(LocalDate.of(1990, 5, 15)); // ~34 years old
        candidate.setPeso(80.0); // >= 50kg

        // When
        Boolean eligible = candidate.isEligibleToDonate();

        // Then
        assertTrue(eligible);
    }

    @Test
    @DisplayName("Should identify ineligible donor - too young")
    void testIsEligibleToDonateToYoung() {
        // Given
        candidate.setDataNasc(LocalDate.now().minusYears(15)); // 15 years old
        candidate.setPeso(80.0);

        // When
        Boolean eligible = candidate.isEligibleToDonate();

        // Then
        assertFalse(eligible);
    }

    @Test
    @DisplayName("Should identify ineligible donor - too old")
    void testIsEligibleToDonateToOld() {
        // Given
        candidate.setDataNasc(LocalDate.now().minusYears(70)); // 70 years old
        candidate.setPeso(80.0);

        // When
        Boolean eligible = candidate.isEligibleToDonate();

        // Then
        assertFalse(eligible);
    }

    @Test
    @DisplayName("Should identify ineligible donor - insufficient weight")
    void testIsEligibleToDonateInsufficientWeight() {
        // Given
        candidate.setDataNasc(LocalDate.of(1990, 5, 15)); // ~34 years old
        candidate.setPeso(40.0); // < 50kg

        // When
        Boolean eligible = candidate.isEligibleToDonate();

        // Then
        assertFalse(eligible);
    }

    @Test
    @DisplayName("Should create candidate with builder pattern")
    void testCandidateBuilder() {
        // When
        Candidate built = Candidate.builder()
                .nome("Test User")
                .cpf("987.654.321-00")
                .build();

        // Then
        assertEquals("Test User", built.getNome());
        assertEquals("987.654.321-00", built.getCpf());
    }
}
