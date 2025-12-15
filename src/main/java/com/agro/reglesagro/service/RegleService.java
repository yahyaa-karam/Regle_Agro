package com.agro.reglesagro.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.agro.reglesagro.model.AnalyseHistory;
import com.agro.reglesagro.model.AnalyseResult;
import com.agro.reglesagro.repository.AnalyseHistoryRepository;

import java.time.LocalDateTime;

@Service
public class RegleService {

    private static final Logger log = LoggerFactory.getLogger(RegleService.class);

    private final AnalyseHistoryRepository repository;

    public RegleService(AnalyseHistoryRepository repository) {
        this.repository = repository;
    }

    // ------------------- HUMIDITE -------------------
    public String verifierHumidite(int humidite) {

        if (humidite < 20) {
            return "Humidité trop faible.";
        } else if (humidite < 40) {
            return "Humidité faible.";
        } else if (humidite <= 70) {
            return "Humidité correcte.";
        } else {
            return "Humidité trop élevée.";
        }
    }

    // ------------------- TEMPERATURE -------------------
    public String verifierTemperature(int temp) {

        if (temp < 10) {
            return "Température trop faible.";
        } else if (temp > 35) {
            return "Température trop élevée.";
        } else {
            return "Température correcte.";
        }
    }

    // ------------------- LUMINOSITE -------------------
    public String verifierLuminosite(int lux) {

        if (lux < 200) {
            return "Luminosité insuffisante.";
        }
        if (lux > 2000) {
            return "Luminosité excessive.";
        }
        return "Luminosité correcte.";
    }

    // ------------------- ANALYSE COMPLETE -------------------
    public AnalyseResult analyser(int temp, int humidite, int lux) {

        String resHum = verifierHumidite(humidite);
        String resTemp = verifierTemperature(temp);
        String resLux = verifierLuminosite(lux);

        String recommandation = "Conditions globalement correctes.";

        //------------------------------
        // ✅ SAUVEGARDE EN BASE H2
        //------------------------------
        AnalyseHistory history = new AnalyseHistory(
                temp,
                humidite,
                lux,
                resTemp,
                resHum,
                resLux,
                recommandation
        );

        repository.save(history);

        //------------------------------
        // ✅ RETOUR AU CLIENT
        //------------------------------
        return new AnalyseResult(
                resHum,
                resTemp,
                resLux,
                recommandation
        );
    }
}
