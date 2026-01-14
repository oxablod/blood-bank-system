package com.wktechnology.bloodbank.presentation.controller;

import com.wktechnology.bloodbank.application.service.CandidateService;
import com.wktechnology.bloodbank.domain.dto.CandidateDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for candidate management endpoints.
 * Provides CRUD operations for candidates.
 */
@RestController
@RequestMapping("/api/v1/candidates")
@RequiredArgsConstructor
public class CandidateController {

    private final CandidateService candidateService;

    /**
     * Get all candidates.
     *
     * @return list of all candidates
     */
    @GetMapping
    public ResponseEntity<List<CandidateDTO>> getAllCandidates() {
        List<CandidateDTO> candidates = candidateService.getAllCandidates();
        return ResponseEntity.ok(candidates);
    }

    /**
     * Get candidate by ID.
     *
     * @param id the candidate ID
     * @return the candidate if found
     */
    @GetMapping("/{id}")
    public ResponseEntity<CandidateDTO> getCandidateById(@PathVariable Long id) {
        CandidateDTO candidate = candidateService.getCandidateById(id);
        if (candidate != null) {
            return ResponseEntity.ok(candidate);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Get candidate by CPF.
     *
     * @param cpf the CPF
     * @return the candidate if found
     */
    @GetMapping("/cpf/{cpf}")
    public ResponseEntity<CandidateDTO> getCandidateByCpf(@PathVariable String cpf) {
        CandidateDTO candidate = candidateService.getCandidateByCpf(cpf);
        if (candidate != null) {
            return ResponseEntity.ok(candidate);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Create a new candidate.
     *
     * @param candidateDTO the candidate data
     * @return the created candidate
     */
    @PostMapping
    public ResponseEntity<CandidateDTO> createCandidate(@RequestBody CandidateDTO candidateDTO) {
        CandidateDTO created = candidateService.createCandidate(candidateDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * Update an existing candidate.
     *
     * @param id the candidate ID
     * @param candidateDTO the updated candidate data
     * @return the updated candidate
     */
    @PutMapping("/{id}")
    public ResponseEntity<CandidateDTO> updateCandidate(
            @PathVariable Long id,
            @RequestBody CandidateDTO candidateDTO) {
        CandidateDTO updated = candidateService.updateCandidate(id, candidateDTO);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Delete a candidate.
     *
     * @param id the candidate ID
     * @return no content response
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCandidate(@PathVariable Long id) {
        candidateService.deleteCandidate(id);
        return ResponseEntity.noContent().build();
    }
}
