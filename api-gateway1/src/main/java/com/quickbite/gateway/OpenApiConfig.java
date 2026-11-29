
package com.quickbite.gateway;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.Components;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI quickBiteOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("QuickBite API Gateway")
                        .version("1.0")
                        .description("QuickBite food delivery APIs"))

                .servers(List.of(
                        new Server().url("http://localhost:8080")
                ))

                .components(new Components()
                        .addSecuritySchemes("Bearer Authentication",
                                new SecurityScheme()
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                        )
                )

                .addSecurityItem(new SecurityRequirement()
                        .addList("Bearer Authentication"));
    }
}
