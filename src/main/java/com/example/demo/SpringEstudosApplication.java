package com.example.demo;

// ESTAS SÃO AS LINHAS QUE DEVEM ESTAR EM FALTA:
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * A anotação @SpringBootApplication é o "coração" do projeto.
 * Ela avisa ao Java que esta é uma aplicação Spring Boot.
 */
@SpringBootApplication
public class SpringEstudosApplication {

    public static void main(String[] args) {
        // Esta linha inicia o servidor e a aplicação
        SpringApplication.run(SpringEstudosApplication.class, args);
    }

}