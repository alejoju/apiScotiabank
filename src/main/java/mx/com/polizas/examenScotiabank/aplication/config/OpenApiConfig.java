package mx.com.polizas.examenScotiabank.aplication.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("API Agregadora Bancaria")
                .version("1.0")
                .description("Servicio que consolida información de ratings y stocks aplicando los 12 factores y modelo de Richardson")
                .contact(new Contact()
                    .name("Equipo Banco")
                    .email("soporte@banco.com"))
                .license(new License()
                    .name("Apache 2.0")
                    .url("http://springdoc.org")));
    }
}