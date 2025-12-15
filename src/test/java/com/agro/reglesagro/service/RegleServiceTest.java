package com.agro.reglesagro.service;

import com.agro.reglesagro.repository.AnalyseHistoryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

public class RegleServiceTest {

    private RegleService regleService;
    private AnalyseHistoryRepository repository;

    @BeforeEach
    void setup() {
        repository = Mockito.mock(AnalyseHistoryRepository.class);
        regleService = new RegleService(repository); // constructeur à ajouter
    }

    @Test
    void testVerifierTemperature() {
        assertEquals("Température correcte.", 
                regleService.verifierTemperature(25));
    }

    @Test
    void testVerifierHumidite() {
        assertEquals("Humidité correcte.",
                regleService.verifierHumidite(50));
    }

    @Test
    void testVerifierLuminosite() {
        assertEquals("Luminosité insuffisante.",
                regleService.verifierLuminosite(50));
    }

    @Test
    void testAnalyse() {
        var result = regleService.analyser(25,50,1500);

        assertEquals("Humidité correcte.", result.getHumidite());
        assertEquals("Température correcte.", result.getTemperature());
        assertEquals("Luminosité correcte.", result.getLuminosite());
    }
}
