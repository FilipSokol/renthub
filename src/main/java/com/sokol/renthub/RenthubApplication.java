package com.sokol.renthub;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@ConfigurationPropertiesScan
@SpringBootApplication
public class RenthubApplication {

    public static void main(String[] args) {
        SpringApplication.run(RenthubApplication.class, args);
    }
}
