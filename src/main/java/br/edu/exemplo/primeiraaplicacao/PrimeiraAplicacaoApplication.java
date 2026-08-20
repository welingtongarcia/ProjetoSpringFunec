package br.edu.exemplo.primeiraaplicacao;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principal da aplicação.
 * 
 * A anotação @SpringBootApplication informa ao Spring Boot que
 * esta é a classe responsável por iniciar o sistema.
 */
@SpringBootApplication
public class PrimeiraAplicacaoApplication {

    public static void main(String[] args) {
        // Inicia o Spring Boot e o servidor Web embutido.
        SpringApplication.run(PrimeiraAplicacaoApplication.class, args);
    }
}
