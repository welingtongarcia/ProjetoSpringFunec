package br.edu.exemplo.primeiraaplicacao.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Primeiro controller da aplicação.
 *
 * @RestController indica que os métodos desta classe poderão
 * responder diretamente às requisições feitas pelo navegador.
 */
@RestController
public class InicioController {

    /**
     * Rota principal.
     * Acessar: http://localhost:8080
     */
    @GetMapping("/")
    public String inicio() {
        return "Minha primeira aplicação Spring Boot!";
    }

    /**
     * Exibe o nome do aluno.
     * Acessar: http://localhost:8080/aluno
     */
    @GetMapping("/aluno")
    public String aluno() {
        return "Aluno: João da Silva";
    }

    /**
     * Exibe o nome do curso.
     * Acessar: http://localhost:8080/curso
     */
    @GetMapping("/curso")
    public String curso() {
        return "Curso: Sistemas de Informação";
    }

    /**
     * Exibe o nome da disciplina.
     * Acessar: http://localhost:8080/disciplina
     */
    @GetMapping("/disciplina")
    public String disciplina() {
        return "Disciplina: Desenvolvimento de Sistemas Web II";
    }

    /**
     * Exemplo de rota com parâmetro.
     *
     * Sem parâmetro:
     * http://localhost:8080/saudacao
     *
     * Com parâmetro:
     * http://localhost:8080/saudacao?nome=Maria
     */
    @GetMapping("/saudacao")
    public String saudacao(
            @RequestParam(defaultValue = "Aluno") String nome) {

        return "Olá, " + nome + "!";
    }

    /**
     * Exercício adicional.
     * Acessar: http://localhost:8080/tecnologia
     */
    @GetMapping("/tecnologia")
    public String tecnologia() {
        return "Tecnologia utilizada: Java + Spring Boot";
    }
}
