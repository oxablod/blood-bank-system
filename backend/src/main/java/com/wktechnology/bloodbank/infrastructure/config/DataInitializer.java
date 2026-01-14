package com.wktechnology.bloodbank.infrastructure.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.wktechnology.bloodbank.domain.entity.Candidate;
import com.wktechnology.bloodbank.infrastructure.repository.CandidateRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

import java.io.InputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * Configuration class for initializing application data.
 * Loads candidate data from JSON file on application startup.
 */
@Configuration
@Slf4j
@RequiredArgsConstructor
public class DataInitializer {

    private final CandidateRepository candidateRepository;

    /**
     * Initialize data from JSON file on application startup.
     *
     * @return CommandLineRunner for data initialization
     */
    @Bean
    public CommandLineRunner initializeData() {
        return args -> {
            try {
                if (candidateRepository.count() == 0) {
                    log.info("Loading candidate data from JSON file...");
                    loadCandidatesFromJson();
                    log.info("Data initialization completed successfully!");
                } else {
                    log.info("Database already contains data. Skipping initialization.");
                }
            } catch (Exception e) {
                log.error("Error initializing data: ", e);
            }
        };
    }

    /**
     * Load candidates from JSON file.
     *
     * @throws Exception if file reading fails
     */
    private void loadCandidatesFromJson() throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        InputStream inputStream = new ClassPathResource("data.json").getInputStream();

        List<Map<String, Object>> candidatesData = Arrays.asList(
                objectMapper.readValue(inputStream, Map[].class)
        );

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        for (Map<String, Object> data : candidatesData) {
            try {
                Candidate candidate = Candidate.builder()
                        .nome((String) data.get("nome"))
                        .cpf((String) data.get("cpf"))
                        .rg((String) data.get("rg"))
                        .dataNasc(LocalDate.parse((String) data.get("data_nasc"), formatter))
                        .sexo((String) data.get("sexo"))
                        .mae((String) data.get("mae"))
                        .pai((String) data.get("pai"))
                        .email((String) data.get("email"))
                        .cep((String) data.get("cep"))
                        .endereco((String) data.get("endereco"))
                        .numero(((Number) data.get("numero")).intValue())
                        .bairro((String) data.get("bairro"))
                        .cidade((String) data.get("cidade"))
                        .estado((String) data.get("estado"))
                        .telefoneFixo((String) data.get("telefone_fixo"))
                        .celular((String) data.get("celular"))
                        .altura(((Number) data.get("altura")).doubleValue())
                        .peso(((Number) data.get("peso")).doubleValue())
                        .tipoSanguineo((String) data.get("tipo_sanguineo"))
                        .build();

                candidateRepository.save(candidate);
            } catch (Exception e) {
                log.warn("Error loading candidate: {}", data.get("nome"), e);
            }
        }

        log.info("Total candidates loaded: {}", candidateRepository.count());
    }
}
