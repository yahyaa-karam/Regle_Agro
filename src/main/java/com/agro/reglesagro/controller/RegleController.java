package com.agro.reglesagro.controller;

import com.agro.reglesagro.model.AnalyseHistory;
import com.agro.reglesagro.model.AnalyseResult;
import com.agro.reglesagro.repository.AnalyseHistoryRepository;
import com.agro.reglesagro.service.RegleService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/regles")
public class RegleController {

    private static final Logger log = LoggerFactory.getLogger(RegleController.class);

    private final RegleService regleService;
    private final AnalyseHistoryRepository repository;

    public RegleController(RegleService regleService, AnalyseHistoryRepository repository) {
        this.regleService = regleService;
        this.repository = repository;
    }

    // --------------------- HUMIDITE ---------------------
    @Operation(summary = "Vérifie l'humidité")
    @GetMapping("/humidite/{valeur}")
    public String verifierHumidite(@PathVariable int valeur) {
        return regleService.verifierHumidite(valeur);
    }

    // --------------------- TEMPERATURE ---------------------
    @Operation(summary = "Vérifie la température")
    @GetMapping("/temperature/{valeur}")
    public String verifierTemperature(@PathVariable int valeur) {
        return regleService.verifierTemperature(valeur);
    }

    // --------------------- LUMINOSITE ---------------------
    @Operation(summary = "Vérifie la luminosité")
    @GetMapping("/luminosite/{valeur}")
    public String verifierLuminosite(@PathVariable int valeur) {
        return regleService.verifierLuminosite(valeur);
    }

    // 🔥 --------------------- ANALYSE SANS PARAMÈTRES ---------------------
    // S’active uniquement si AUCUN paramètre n'est présent
    @GetMapping(value = "/analyse", params = {"!temperature", "!humidite", "!luminosite"})
    public ResponseEntity<String> analyseSansParam() {
        return ResponseEntity.badRequest().body(
                "Erreur : paramètres manquants.\n" +
                "Veuillez fournir : temperature, humidite, luminosite.\n" +
                "Exemple : /regles/analyse?temperature=30&humidite=40&luminosite=1500"
        );
    }

    // 🔥 --------------------- ANALYSE AVEC PARAMÈTRES ---------------------
    @Operation(summary = "Analyse complète selon les règles agro-intelligentes")
    @GetMapping(value = "/analyse", params = {"temperature", "humidite", "luminosite"})
    public AnalyseResult analyser(
            @Parameter(description = "Température en °C")
            @RequestParam @Min(-20) @Max(60) int temperature,

            @Parameter(description = "Humidité en %")
            @RequestParam @Min(0) @Max(100) int humidite,

            @Parameter(description = "Luminosité en lux")
            @RequestParam @Min(0) @Max(5000) int luminosite
    ) {
        log.info("Analyse → temp={}, hum={}, lux={}", temperature, humidite, luminosite);
        return regleService.analyser(temperature, humidite, luminosite);
    }

    // --------------------- HISTORIQUE ---------------------
    @CrossOrigin(origins = "*")
    @GetMapping("/historique")
    public List<AnalyseHistory> getHistorique() {
        return repository.findAll();
    }
}
