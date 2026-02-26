package com.liverpool.customers.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
        public OpenAPI customerServiceOpenAPI() {
                return new OpenAPI()
                                .info(new Info()
                                                .title("Customer Service API")
                                                .description("REST API for managing Liverpool customers. " +
                                                                "Provides CRUD operations for customer data including "
                                                                +
                                                                "name, email, and shipping address.")
                                                .version("1.0.0")
                                                .contact(new Contact()
                                                                .name("Liverpool Development Team")
                                                                .email("dev@liverpool.com")));
        }
}
