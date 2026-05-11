package com.magmutual.users;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(
    title = "MagMutual Users API",
    version = "1.0",
    description = "Search, paginate, fun jokes."
))
public class MagMutualApplication {
    public static void main(String[] args) {
        SpringApplication.run(MagMutualApplication.class, args);
    }
}
