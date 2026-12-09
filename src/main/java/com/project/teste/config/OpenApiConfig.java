package com.project.teste.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "API de Cadastro e Endereços",
                version = "1.0.0",
                description = "API REST para cadastro de usuários e endereços com consulta ao ViaCEP.",
                contact = @Contact(name = "Equipe do projeto")
        )
)
@SecurityScheme(
        name = "basicAuth",
        type = SecuritySchemeType.HTTP,
        scheme = "basic",
        description = "Use as credenciais configuradas nas variáveis API_USER e API_PASSWORD."
)
public class OpenApiConfig {
}
