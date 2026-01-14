package com.wktechnology.bloodbank.application.service;

import com.wktechnology.bloodbank.domain.dto.AnalysisResponseDTO;
import com.wktechnology.bloodbank.domain.dto.PossibleDonorsByBloodTypeResponseDTO;
import com.wktechnology.bloodbank.domain.entity.Candidate;
import com.wktechnology.bloodbank.infrastructure.repository.CandidateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Service for analyzing blood bank candidate data.
 * Implements use cases for candidate analysis and blood type compatibility.
 */
@Service
@RequiredArgsConstructor
public class CandidateAnalysisService {

    private final CandidateRepository candidateRepository;

    /**
     * Get count of candidates by state.
     *
     * @return map with state as key and candidate count as value
     */
    public Map<String, Long> getCandidatesByState() {
        List<String> states = candidateRepository.findAllDistinctEstados();
        return states.stream()
                .collect(Collectors.toMap(
                        state -> state,
                        candidateRepository::countByEstado
                ));
    }

    /**
     * Calculate average BMI by age range.
     * Age ranges: 0-10, 11-20, 21-30, etc.
     *
     * @return map with age range as key and average BMI as value
     */
    public Map<String, Double> getAverageBMIByAgeRange() {
        List<Candidate> candidates = candidateRepository.findAll();

        return candidates.stream()
                .collect(Collectors.groupingBy(
                        this::getAgeRange,
                        Collectors.averagingDouble(Candidate::calculateBMI)
                ))
                .entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
    }

    /**
     * Calculate percentage of obese people by gender.
     *
     * @return map with gender as key and obesity percentage as value
     */
    public Map<String, Double> getObesityPercentageByGender() {
        List<Candidate> candidates = candidateRepository.findAll();

        Map<String, Double> result = new HashMap<>();

        List<Candidate> males = candidates.stream()
                .filter(c -> "Masculino".equalsIgnoreCase(c.getSexo()))
                .toList();

        List<Candidate> females = candidates.stream()
                .filter(c -> "Feminino".equalsIgnoreCase(c.getSexo()))
                .toList();

        if (!males.isEmpty()) {
            long obeseMales = males.stream()
                    .filter(Candidate::isObese)
                    .count();
            double malePercentage = (obeseMales * 100.0) / males.size();
            result.put("Masculino", Math.round(malePercentage * 100.0) / 100.0);
        }

        if (!females.isEmpty()) {
            long obeseFemales = females.stream()
                    .filter(Candidate::isObese)
                    .count();
            double femalePercentage = (obeseFemales * 100.0) / females.size();
            result.put("Feminino", Math.round(femalePercentage * 100.0) / 100.0);
        }

        return result;
    }

    /**
     * Calculate average age by blood type.
     *
     * @return map with blood type as key and average age as value
     */
    public Map<String, Double> getAverageAgeByBloodType() {
        List<Candidate> candidates = candidateRepository.findAll();

        return candidates.stream()
                .collect(Collectors.groupingBy(
                        Candidate::getTipoSanguineo,
                        Collectors.averagingInt(Candidate::calculateAge)
                ))
                .entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> Math.round(entry.getValue() * 100.0) / 100.0,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
    }

    /**
     * Get count of possible donors for each blood type receptor.
     * Based on blood type compatibility rules.
     *
     * @return map with blood type as key and possible donor count as value
     */
    public Map<String, Long> getPossibleDonorsByBloodType() {
        List<Candidate> eligibleDonors = candidateRepository.findAll().stream()
                .filter(Candidate::isEligibleToDonate)
                .toList();

        Map<String, Long> donorsByType = new HashMap<>();
        Map<String, List<String>> matrix = getBloodTypeCompatibilityMatrix();

        for (String receptorType : matrix.keySet()) {
            List<String> compatibleTypes = matrix.get(receptorType);
            long count = eligibleDonors.stream()
                    .filter(c -> compatibleTypes.contains(c.getTipoSanguineo()))
                    .count();
            donorsByType.put(receptorType, count);
        }
        return donorsByType;
    }

    public PossibleDonorsByBloodTypeResponseDTO getPossibleDonorsByBloodTypeResponse() {
        List<Candidate> eligibleDonors = candidateRepository.findAll().stream()
                .filter(Candidate::isEligibleToDonate)
                .toList();

        Map<String, Long> map = getPossibleDonorsByBloodType();

        return PossibleDonorsByBloodTypeResponseDTO.builder()
                .totalEligibleDonors((long) eligibleDonors.size())
                .possibleDonorsByReceptorBloodType(map)
                .build();
    }

    /**
     * Get complete analysis of candidates.
     *
     * @return AnalysisResponseDTO with all analysis data
     */
    public AnalysisResponseDTO getCompleteAnalysis() {
        Map<String, Double> obesityByGender = getObesityPercentageByGender();

        return AnalysisResponseDTO.builder()
                .candidatesByState(getCandidatesByState())
                .averageBMIByAgeRange(getAverageBMIByAgeRange())
                .obesePercentageMale(obesityByGender.getOrDefault("Masculino", 0.0))
                .obesePercentageFemale(obesityByGender.getOrDefault("Feminino", 0.0))
                .averageAgeByBloodType(getAverageAgeByBloodType())
                .possibleDonorsByBloodType(getPossibleDonorsByBloodType())
                .totalEligibleDonors(getTotalEligibleDonors())
                .build();
    }


    /**
     * Get age range for a candidate.
     * Ranges: 0-10, 11-20, 21-30, etc.
     *
     * @param candidate the candidate
     * @return age range as string
     */
    private String getAgeRange(Candidate candidate) {
        Integer age = candidate.calculateAge();
        int rangeStart = (age / 10) * 10;
        int rangeEnd = rangeStart + 10;
        return rangeStart + " - " + rangeEnd;
    }

    /**
     * Blood type compatibility matrix.
     * Key: receptor blood type
     * Value: list of compatible donor blood types
     *
     * @return compatibility matrix
     */
    private Map<String, List<String>> getBloodTypeCompatibilityMatrix() {
        Map<String, List<String>> matrix = new HashMap<>();

        matrix.put("A+", Arrays.asList("A+", "A-", "O+", "O-"));
        matrix.put("A-", Arrays.asList("A-", "O-"));
        matrix.put("B+", Arrays.asList("B+", "B-", "O+", "O-"));
        matrix.put("B-", Arrays.asList("B-", "O-"));
        matrix.put("AB+", Arrays.asList("A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"));
        matrix.put("AB-", Arrays.asList("A-", "B-", "AB-", "O-"));
        matrix.put("O+", Arrays.asList("O+", "O-"));
        matrix.put("O-", Arrays.asList("O-"));

        return matrix;
    }

    public long getTotalEligibleDonors() {
        return candidateRepository.findAll().stream()
                .filter(Candidate::isEligibleToDonate)
                .count();
    }

}
