package com.mod1.citizenapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {
        "com.mod1.citizenapp",
        "com.mod1.citizen"
})
public class Modulo1Application {

    public static void main(String[] args) {
        SpringApplication.run(Modulo1Application.class, args);
    }
}
