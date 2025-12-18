package com.hybridcar.soap;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SoapApplication {
    public static void main(String[] args) {
        SpringApplication.run(SoapApplication.class, args);
        System.out.println(" Service SOAP démarré sur : http://localhost:8888/ws/vehicle");
        System.out.println(" WSDL : http://localhost:8888/ws/vehicle?wsdl");
    }
}