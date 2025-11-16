package com.example.OurWeeding.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenAPIConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Our Weeding API")
                        .version("1.0.0")
                        .description("API documentation for Spring Boot + Supabase project.")
                        .contact(new Contact()
                                .name("Dung Nguyen")
                                .email("dungnguyenx2077@gmail.com")));
    }
}
