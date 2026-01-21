package com.leads.clientregistrationopenarchitecture.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Value("${server.port:8081}")
    private String serverPort;

    @Bean
    public OpenAPI clientRegistrationOpenAPI() {
        Server devServer = new Server();
        devServer.setUrl("http://localhost:" + serverPort);
        devServer.setDescription("Development Server");

        Contact contact = new Contact();
        contact.setEmail("mehedihasan81007@gmail.com");
        contact.setName("Mehedi Hasan");
        contact.setUrl("https://www.leads.com.bd");

        License mitLicense = new License()
                .name("Internal Use Only")
                .url("https://www.leads.com.bd/license");

        Info info = new Info()
                .title("Client Registration System API")
                .version("1.0.0")
                .contact(contact)
                .description("RESTful API for Client Registration System with Oracle Database Integration")
                .termsOfService("https://www.leads.com.bd/terms")
                .license(mitLicense);

        return new OpenAPI()
                .info(info)
                .servers(List.of(devServer));
    }
}