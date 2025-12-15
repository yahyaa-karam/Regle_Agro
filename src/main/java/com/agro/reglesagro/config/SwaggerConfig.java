package com.agro.reglesagro.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("Microservice Agro - Analyse Environnementale")
                .version("1.0")
                .description("API permettant d'analyser la température, l'humidité et la luminosité selon des règles agro-intelligentes.")
                .contact(new Contact()
                    .name("Yahya")
                    .email("support@agro.com")
                )
                .license(new License()
                    .name("Apache 2.0")
                    .url("http://springdoc.org")
                )
            );
    }
}
