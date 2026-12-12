# Sistema Escola de Idiomas

Trabalho Prático Final de **Programação de Computadores III** (IFPR Campus Palmas, Prof. João Victor Motta).

**Equipe:** LETÍCIA DE RAMOS PACHECO e ISABELA DO AMARAL

**Vídeo de demonstração:** link do video

## Sobre o sistema

Sistema desktop em Java (Swing + MySQL) para uma escola de idiomas. Ele controla:

- **Turmas** (entidade principal): idioma, nível, horário, capacidade, vagas ocupadas e professor responsável. Situação: *Aberta* ou *Lotada*.
- **Pessoas**, em herança: `Pessoa` → `Estudante` (nível) e `Professor` (idioma que ensina).
- **Matrículas** (operação com data): ligam um estudante a uma turma. Ao matricular, a turma ocupa uma vaga; ao encerrar a matrícula, a vaga é liberada.

Funcionalidades: CRUD completo de turmas e de pessoas, listagem de estudantes e professores juntos (polimorfismo), busca por idioma e por nome, matrícula e encerramento com data, bloqueio de operações inválidas (turma lotada, matrícula repetida, matrícula já encerrada, exclusão de registro com vínculo, CPF repetido) e validação dos campos com mensagens claras.

## Tecnologias

- Java e NetBeans (projeto Java with Ant)
- Swing com o GUI Builder do NetBeans
- MySQL + MySQL Workbench
- JDBC com o driver MySQL Connector/J (pasta `lib/`)
- Git e GitHub

## Como rodar

1. Abra o arquivo `banco/escola_idiomas.sql` no MySQL Workbench e execute o script inteiro. Ele cria o banco `escola_idiomas`, as tabelas, o usuário `escola_user` (senha `escola123`) e alguns dados de teste.
2. Abra o projeto no NetBeans (**File → Open Project**).
3. Confira se o driver da pasta `lib/` está em **Properties → Libraries → Classpath**.
4. Rode o projeto (**Run Project**). A classe principal é `aplicacao.Main`.

## Estrutura (MVC)

```
src/
├── aplicacao/      Main (inicia o sistema) e TesteConsole (teste das camadas no console)
├── modelo/         Pessoa, Estudante, Professor, Turma, Matricula
├── visao/          TelaPrincipal, TelaTurmas, TelaPessoas, TelaMatriculas
├── controlador/    PessoaController, TurmaController, MatriculaController
└── persistencia/   ConexaoBD, PessoaDao, TurmaDao, MatriculaDao
```

A visão só fala com o controlador; o controlador valida e aplica as regras; só a persistência tem SQL.

## Diagrama de classes

```mermaid
classDiagram
    Pessoa <|-- Estudante
    Pessoa <|-- Professor
    Turma --> Professor : professor
    Matricula --> Estudante : estudante
    Matricula --> Turma : turma

    class Pessoa {
        #int id
        #String nome
        #String cpf
        +getTipo() String
        +getDetalhes() String
        +exibirDados() void
    }
    class Estudante {
        -String nivel
        +getTipo() String
        +getDetalhes() String
        +exibirDados() void
    }
    class Professor {
        -String idioma
        +getTipo() String
        +getDetalhes() String
        +exibirDados() void
    }
    class Turma {
        -int id
        -String idioma
        -String nivel
        -String horario
        -int capacidade
        -int vagasOcupadas
        -Professor professor
        +isLotada() boolean
        +getSituacao() String
    }
    class Matricula {
        -int id
        -Estudante estudante
        -Turma turma
        -LocalDate dataMatricula
        -LocalDate dataEncerramento
        +isAtiva() boolean
        +getSituacao() String
    }
```

## Modelo do banco

```mermaid
erDiagram
    PESSOAS ||--o{ TURMAS : "id_professor"
    PESSOAS ||--o{ MATRICULAS : "id_estudante"
    TURMAS ||--o{ MATRICULAS : "id_turma"

    PESSOAS {
        int id PK
        varchar nome
        varchar cpf UK
        enum tipo "ESTUDANTE ou PROFESSOR"
        varchar nivel "so estudante"
        varchar idioma "so professor"
    }
    TURMAS {
        int id PK
        varchar idioma
        varchar nivel
        varchar horario
        int capacidade
        int vagas_ocupadas
        int id_professor FK
    }
    MATRICULAS {
        int id PK
        int id_estudante FK
        int id_turma FK
        date data_matricula
        date data_encerramento "NULL = ativa"
    }
```
