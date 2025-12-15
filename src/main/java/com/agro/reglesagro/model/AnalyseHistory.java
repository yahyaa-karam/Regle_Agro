package com.agro.reglesagro.model;

import jakarta.persistence.*;
import lombok.Data;


import java.time.LocalDateTime;

@Data
@Entity
public class AnalyseHistory {
public AnalyseHistory(int temperature, int humidite, int luminosite,
                      String messageTemperature, String messageHumidite,
                      String messageLuminosite, String recommandation) {
    this.temperature = temperature;
    this.humidite = humidite;
    this.luminosite = luminosite;
    this.messageTemperature = messageTemperature;
    this.messageHumidite = messageHumidite;
    this.messageLuminosite = messageLuminosite;
    this.recommandation = recommandation;
    this.dateAnalyse = LocalDateTime.now();
}
public Long getId() { return id; }
public int getTemperature() { return temperature; }
public int getHumidite() { return humidite; }
public int getLuminosite() { return luminosite; }
public String getMessageTemperature() { return messageTemperature; }
public String getMessageHumidite() { return messageHumidite; }
public String getMessageLuminosite() { return messageLuminosite; }
public String getRecommandation() { return recommandation; }
public LocalDateTime getDateAnalyse() { return dateAnalyse; }

public AnalyseHistory() {}
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int temperature;
    private int humidite;
    private int luminosite;

    private String messageTemperature;
    private String messageHumidite;
    private String messageLuminosite;
    private String recommandation;

    private LocalDateTime dateAnalyse;
}
