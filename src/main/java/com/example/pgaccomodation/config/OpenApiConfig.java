package com.example.pgaccomodation.config;
 
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;
 
@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "PG Accommodation Management API",
        version = "1.0",
        description = "APIs for managing PG places, owners, cities and availability"
    )
)
public class OpenApiConfig {
}
 