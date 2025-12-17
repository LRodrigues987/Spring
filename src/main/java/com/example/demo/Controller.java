package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    /**
     * 1. Usando @PathVariable
     * O valor entre chaves {nome} na URL é passado para a variável 'nome'.
     * Teste: http://localhost:8080/ola/TeuNome
     */
    @GetMapping("/ola/{nome}")
    public String dizerOla(@PathVariable String nome) {
        return "Olá, " + nome + "! Este é um parâmetro de caminho (Path Variable).";
    }

    /**
     * 2. Usando @RequestParam
     * Captura valores que vêm após o '?' na URL.
     * defaultValue: define o que mostrar se o utilizador não passar o nome.
     * Teste: http://localhost:8080/saudacao?nome=Aspirante
     */
    @GetMapping("/saudacao")
    public String saudacaoCustomizada(@RequestParam(defaultValue = "Visitante") String nome) {
        return "Bem-vindo, " + nome + "! Este é um parâmetro de consulta (Request Param).";
    }
}