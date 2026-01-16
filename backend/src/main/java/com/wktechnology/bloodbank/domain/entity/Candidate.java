package com.wktechnology.bloodbank.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * Candidate entity representing a blood bank candidate.
 * Contains personal information, health metrics, and blood type data.
 */
@Entity
@Table(name = "candidates")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Candidate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false, unique = true)
    private String cpf;

    @Column(nullable = false)
    private String rg;

    @Column(nullable = false)
    private LocalDate dataNasc;

    @Column(nullable = false)
    private String sexo;

    @Column(nullable = false)
    private String mae;

    @Column(nullable = false)
    private String pai;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String cep;

    @Column(nullable = false)
    private String endereco;

    @Column(nullable = false)
    private Integer numero;

    @Column(nullable = false)
    private String bairro;

    @Column(nullable = false)
    private String cidade;

    @Column(nullable = false)
    private String estado;

    @Column(nullable = false)
    private String telefoneFixo;

    @Column(nullable = false)
    private String celular;

    @Column(nullable = false)
    private Double altura;

    @Column(nullable = false)
    private Double peso;

    @Column(nullable = false)
    private String tipoSanguineo;

    /**
     * Calculates the IMC (Body Mass Index) for the candidate.
     * IMC = weight / (height^2)
     *
     * @return the calculated IMC value
     */
    public Double calculateIMC() {
        if (altura == null || altura <= 0 || peso == null || peso <= 0) {
            return 0.0;
        }
        return peso / (altura * altura);
    }

    /**
     * Determines if the candidate is obese.
     * Obesity is defined as IMC > 30
     *
     * @return true if IMC > 30, false otherwise
     */
    public Boolean isObese() {
        return calculateIMC() > 30;
    }

    /**
     * Calculates the age of the candidate based on birth date.
     *
     * @return the age in years
     */
    public Integer calculateAge() {
        if (dataNasc == null) {
            return 0;
        }
        LocalDate today = LocalDate.now();
        int age = today.getYear() - dataNasc.getYear();
        if (today.getMonthValue() < dataNasc.getMonthValue() ||
            (today.getMonthValue() == dataNasc.getMonthValue() && today.getDayOfMonth() < dataNasc.getDayOfMonth())) {
            age--;
        }
        return age;
    }

    /**
     * Determines if the candidate is eligible to donate blood.
     * Requirements: age between 16 and 69, weight >= 50kg
     *
     * @return true if eligible, false otherwise
     */
    public Boolean isEligibleToDonate() {
        Integer age = calculateAge();
        return age >= 16 && age <= 69 && peso >= 50;
    }
}
