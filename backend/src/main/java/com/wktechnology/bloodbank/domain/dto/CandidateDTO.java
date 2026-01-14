package com.wktechnology.bloodbank.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * Data Transfer Object for Candidate entity.
 * Used for API responses and data transfer between layers.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CandidateDTO {

    private Long id;
    private String nome;
    private String cpf;
    private String rg;
    private LocalDate dataNasc;
    private String sexo;
    private String mae;
    private String pai;
    private String email;
    private String cep;
    private String endereco;
    private Integer numero;
    private String bairro;
    private String cidade;
    private String estado;
    private String telefoneFixo;
    private String celular;
    private Double altura;
    private Double peso;
    private String tipoSanguineo;
    private Double bmi;
    private Integer age;
    private Boolean isObese;
    private Boolean isEligibleToDonate;
}
