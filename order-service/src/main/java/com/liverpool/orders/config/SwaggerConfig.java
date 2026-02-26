package com.liverpool.orders.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI orderServiceOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Order Service API")
                        .description("REST API for managing Liverpool orders. " +
                                "Provides CRUD operations for orders including " +
                                "product items, quantities, pricing, and order status tracking.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Liverpool Development Team")
                                .email("dev@liverpool.com")));
    }
}
