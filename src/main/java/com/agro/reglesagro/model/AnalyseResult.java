package com.agro.reglesagro.model;
import com.fasterxml.jackson.annotation.JsonInclude;
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AnalyseResult {

    private String humidite;
    private String temperature;
    private String luminosite;
    private String recommandationGenerale;

    // 🔥 Ajout des 3 champs pour les messages individuels
    private String humiditeMessage;
    private String temperatureMessage;
    private String luminositeMessage;

    public AnalyseResult(String humidite, String temperature, String luminosite, String recommandationGenerale) {
        this.humidite = humidite;
        this.temperature = temperature;
        this.luminosite = luminosite;
        this.recommandationGenerale = recommandationGenerale;
    }

    // 👉 Nouveau constructeur utilisé pour les tests unitaires
    public AnalyseResult(String temperatureMessage, String humiditeMessage, String luminositeMessage) {
        this.temperatureMessage = temperatureMessage;
        this.humiditeMessage = humiditeMessage;
        this.luminositeMessage = luminositeMessage;
    }

    // ===== GETTERS ORIGINAUX =====
    public String getHumidite() { return humidite; }
    public String getTemperature() { return temperature; }
    public String getLuminosite() { return luminosite; }
    public String getRecommandationGenerale() { return recommandationGenerale; }

    // ===== GETTERS POUR LES TESTS =====
    public String getHumiditeMessage() { return humiditeMessage; }
    public String getTemperatureMessage() { return temperatureMessage; }
    public String getLuminositeMessage() { return luminositeMessage; }

    // ===== SETTERS =====
    public void setTemperatureMessage(String msg) { this.temperatureMessage = msg; }
    public void setHumiditeMessage(String msg) { this.humiditeMessage = msg; }
    public void setLuminositeMessage(String msg) { this.luminositeMessage = msg; }
}
