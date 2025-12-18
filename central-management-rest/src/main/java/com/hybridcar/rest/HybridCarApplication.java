package com.hybridcar.rest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class HybridCarApplication {
    public static void main(String[] args) {
        SpringApplication.run(HybridCarApplication.class, args);
        System.out.println(" Service REST démarré sur : http://localhost:8080");
        System.out.println(" H2 Console : http://localhost:8080/h2-console");
        System.out.println(" API Base : http://localhost:8080/api");
    }
}