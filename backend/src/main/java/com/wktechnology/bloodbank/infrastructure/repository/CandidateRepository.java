package com.wktechnology.bloodbank.infrastructure.repository;

import com.wktechnology.bloodbank.domain.entity.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Candidate entity.
 * Provides database operations for candidates.
 */
@Repository
public interface CandidateRepository extends JpaRepository<Candidate, Long> {

    /**
     * Find a candidate by CPF.
     *
     * @param cpf the CPF to search for
     * @return Optional containing the candidate if found
     */
    Optional<Candidate> findByCpf(String cpf);

    /**
     * Find all candidates by state.
     *
     * @param estado the state code (UF)
     * @return list of candidates in the specified state
     */
    List<Candidate> findByEstado(String estado);

    /**
     * Find all candidates by blood type.
     *
     * @param tipoSanguineo the blood type
     * @return list of candidates with the specified blood type
     */
    List<Candidate> findByTipoSanguineo(String tipoSanguineo);

    /**
     * Find all candidates by gender.
     *
     * @param sexo the gender
     * @return list of candidates with the specified gender
     */
    List<Candidate> findBySexo(String sexo);

    /**
     * Count candidates by state.
     *
     * @param estado the state code
     * @return number of candidates in the state
     */
    Long countByEstado(String estado);

    /**
     * Get all unique states with candidates.
     *
     * @return list of all unique states
     */
    @Query("SELECT DISTINCT c.estado FROM Candidate c ORDER BY c.estado")
    List<String> findAllDistinctEstados();

    /**
     * Get all unique blood types.
     *
     * @return list of all unique blood types
     */
    @Query("SELECT DISTINCT c.tipoSanguineo FROM Candidate c ORDER BY c.tipoSanguineo")
    List<String> findAllDistinctBloodTypes();
}
