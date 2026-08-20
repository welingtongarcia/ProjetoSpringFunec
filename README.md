# Primeira Aplicação Spring Boot — NetBeans

Projeto introdutório para a disciplina Desenvolvimento de Sistemas Web II.

## Requisitos

- Java JDK 17 ou superior
- Apache NetBeans
- Conexão com a Internet na primeira abertura, para o Maven baixar dependências

## Como abrir no NetBeans

1. Extraia o ZIP do projeto.
2. Abra o Apache NetBeans.
3. Acesse `File > Open Project`.
4. Selecione a pasta `primeira-aplicacao-netbeans`.
5. Confirme que a pasta contém o arquivo `pom.xml`.
6. Clique em `Open Project`.
7. Aguarde o Maven baixar e indexar as dependências.

## Como executar

### Opção 1
Clique com o botão direito sobre o projeto e selecione `Run`.

### Opção 2
Abra:

`Source Packages > br.edu.exemplo.primeiraaplicacao > PrimeiraAplicacaoApplication.java`

Clique com o botão direito na classe e selecione `Run File`.

Quando a aplicação iniciar, o console deverá indicar que o servidor está ativo.

## Rotas para testar

- http://localhost:8080
- http://localhost:8080/aluno
- http://localhost:8080/curso
- http://localhost:8080/disciplina
- http://localhost:8080/saudacao
- http://localhost:8080/saudacao?nome=Maria
- http://localhost:8080/tecnologia

## Estrutura principal

```text
src/main/java/br/edu/exemplo/primeiraaplicacao
├── PrimeiraAplicacaoApplication.java
└── controller
    └── InicioController.java
```

## Conceitos demonstrados

- Spring Boot
- Spring Web
- `@SpringBootApplication`
- `@RestController`
- `@GetMapping`
- `@RequestParam`
- rotas HTTP
- servidor Web embutido
- projeto Maven
