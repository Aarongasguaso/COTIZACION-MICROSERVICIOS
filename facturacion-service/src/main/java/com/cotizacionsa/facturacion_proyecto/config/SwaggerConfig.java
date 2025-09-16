package com.cotizacionsa.facturacion_proyecto.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springdoc.core.models.GroupedOpenApi; // <-- este es el import correcto en v2.2.0

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Facturación Service API")
                        .version("1.0")
                        .description("API para gestión de facturación"));
    }

    @Bean
    public GroupedOpenApi facturacionApi() {
        return GroupedOpenApi.builder()
                .group("facturacion")
                .packagesToScan("com.cotizacionsa.facturacion_proyecto.controller")
                .build();
    }
}
