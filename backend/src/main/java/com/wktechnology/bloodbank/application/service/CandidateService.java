package com.wktechnology.bloodbank.application.service;

import com.wktechnology.bloodbank.domain.dto.CandidateDTO;
import com.wktechnology.bloodbank.domain.entity.Candidate;
import com.wktechnology.bloodbank.infrastructure.repository.CandidateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service for managing candidates.
 * Handles CRUD operations and candidate data transformation.
 */
@Service
@RequiredArgsConstructor
public class CandidateService {

    private final CandidateRepository candidateRepository;

    /**
     * Get all candidates.
     *
     * @return list of candidate DTOs
     */
    @Transactional(readOnly = true)
    public List<CandidateDTO> getAllCandidates() {
        return candidateRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get candidate by ID.
     *
     * @param id the candidate ID
     * @return candidate DTO if found
     */
    @Transactional(readOnly = true)
    public CandidateDTO getCandidateById(Long id) {
        return candidateRepository.findById(id)
                .map(this::convertToDTO)
                .orElse(null);
    }

    /**
     * Get candidate by CPF.
     *
     * @param cpf the CPF
     * @return candidate DTO if found
     */
    @Transactional(readOnly = true)
    public CandidateDTO getCandidateByCpf(String cpf) {
        return candidateRepository.findByCpf(cpf)
                .map(this::convertToDTO)
                .orElse(null);
    }

    /**
     * Create a new candidate.
     *
     * @param candidateDTO the candidate data
     * @return the created candidate DTO
     */
    @Transactional
    public CandidateDTO createCandidate(CandidateDTO candidateDTO) {
        Candidate candidate = convertToEntity(candidateDTO);
        Candidate saved = candidateRepository.save(candidate);
        return convertToDTO(saved);
    }

    /**
     * Update an existing candidate.
     *
     * @param id the candidate ID
     * @param candidateDTO the updated candidate data
     * @return the updated candidate DTO
     */
    @Transactional
    public CandidateDTO updateCandidate(Long id, CandidateDTO candidateDTO) {
        return candidateRepository.findById(id)
                .map(candidate -> {
                    candidate.setNome(candidateDTO.getNome());
                    candidate.setRg(candidateDTO.getRg());
                    candidate.setSexo(candidateDTO.getSexo());
                    candidate.setMae(candidateDTO.getMae());
                    candidate.setPai(candidateDTO.getPai());
                    candidate.setEmail(candidateDTO.getEmail());
                    candidate.setCep(candidateDTO.getCep());
                    candidate.setEndereco(candidateDTO.getEndereco());
                    candidate.setNumero(candidateDTO.getNumero());
                    candidate.setBairro(candidateDTO.getBairro());
                    candidate.setCidade(candidateDTO.getCidade());
                    candidate.setEstado(candidateDTO.getEstado());
                    candidate.setTelefoneFixo(candidateDTO.getTelefoneFixo());
                    candidate.setCelular(candidateDTO.getCelular());
                    candidate.setAltura(candidateDTO.getAltura());
                    candidate.setPeso(candidateDTO.getPeso());
                    candidate.setTipoSanguineo(candidateDTO.getTipoSanguineo());
                    
                    Candidate updated = candidateRepository.save(candidate);
                    return convertToDTO(updated);
                })
                .orElse(null);
    }

    /**
     * Delete a candidate.
     *
     * @param id the candidate ID
     */
    @Transactional
    public void deleteCandidate(Long id) {
        candidateRepository.deleteById(id);
    }

    /**
     * Convert Candidate entity to DTO.
     *
     * @param candidate the entity
     * @return the DTO
     */
    private CandidateDTO convertToDTO(Candidate candidate) {
        return CandidateDTO.builder()
                .id(candidate.getId())
                .nome(candidate.getNome())
                .cpf(candidate.getCpf())
                .rg(candidate.getRg())
                .dataNasc(candidate.getDataNasc())
                .sexo(candidate.getSexo())
                .mae(candidate.getMae())
                .pai(candidate.getPai())
                .email(candidate.getEmail())
                .cep(candidate.getCep())
                .endereco(candidate.getEndereco())
                .numero(candidate.getNumero())
                .bairro(candidate.getBairro())
                .cidade(candidate.getCidade())
                .estado(candidate.getEstado())
                .telefoneFixo(candidate.getTelefoneFixo())
                .celular(candidate.getCelular())
                .altura(candidate.getAltura())
                .peso(candidate.getPeso())
                .tipoSanguineo(candidate.getTipoSanguineo())
                .bmi(candidate.calculateBMI())
                .age(candidate.calculateAge())
                .isObese(candidate.isObese())
                .isEligibleToDonate(candidate.isEligibleToDonate())
                .build();
    }

    /**
     * Convert DTO to Candidate entity.
     *
     * @param candidateDTO the DTO
     * @return the entity
     */
    private Candidate convertToEntity(CandidateDTO candidateDTO) {
        return Candidate.builder()
                .id(candidateDTO.getId())
                .nome(candidateDTO.getNome())
                .cpf(candidateDTO.getCpf())
                .rg(candidateDTO.getRg())
                .dataNasc(candidateDTO.getDataNasc())
                .sexo(candidateDTO.getSexo())
                .mae(candidateDTO.getMae())
                .pai(candidateDTO.getPai())
                .email(candidateDTO.getEmail())
                .cep(candidateDTO.getCep())
                .endereco(candidateDTO.getEndereco())
                .numero(candidateDTO.getNumero())
                .bairro(candidateDTO.getBairro())
                .cidade(candidateDTO.getCidade())
                .estado(candidateDTO.getEstado())
                .telefoneFixo(candidateDTO.getTelefoneFixo())
                .celular(candidateDTO.getCelular())
                .altura(candidateDTO.getAltura())
                .peso(candidateDTO.getPeso())
                .tipoSanguineo(candidateDTO.getTipoSanguineo())
                .build();
    }
}
