package com.k4.proyecto_k4.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenApi(){
        return new OpenAPI()
                .info(new Info()
                        .title("Sistema de gestión campus K4")
                        .version("1.0")
                        .description("Esta ejemplo es para enseñar como se usa swagger!"));
    }
}
