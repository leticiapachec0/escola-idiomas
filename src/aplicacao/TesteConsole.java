/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacao;

import controlador.MatriculaController;
import controlador.PessoaController;
import controlador.TurmaController;
import modelo.Matricula;
import modelo.Pessoa;
import modelo.Turma;


/**
 *
 * @author Pichau
 */


public class TesteConsole {
    
     public static void main(String[] args) {
        PessoaController pessoaController = new PessoaController();
        TurmaController turmaController = new TurmaController();
        MatriculaController matriculaController = new MatriculaController();

        // POLIMORFISMO: a lista e de Pessoa, mas cada objeto executa
        // a sua propria versao de exibirDados() (Estudante ou Professor)
        System.out.println("=== Pessoas cadastradas ===");
        for (Pessoa p : pessoaController.listarPessoas()) {
            System.out.println("[" + p.getTipo() + "]");
            p.exibirDados();
            System.out.println("---");
        }

        System.out.println("\n=== Turmas ===");
        for (Turma t : turmaController.listarTurmas()) {
            System.out.println(t + " | Prof.: " + t.getProfessor().getNome()
                    + " | Vagas: " + t.getVagasOcupadas() + "/" + t.getCapacidade()
                    + " | " + t.getSituacao());
        }

        System.out.println("\n=== Matrículas ===");
        for (Matricula m : matriculaController.listarMatriculas()) {
            System.out.println(m.getEstudante().getNome() + " -> " + m.getTurma()
                    + " | " + matriculaController.formatarData(m.getDataMatricula())
                    + " | " + m.getSituacao());
        }

        System.out.println("\n=== Busca de turmas por 'ing' ===");
        for (Turma t : turmaController.buscarTurmas("ing")) {
            System.out.println(t);
        }

        // Teste de validacao: mostra a mensagem de erro sem travar o programa
        System.out.println("\n=== Teste de validação ===");
        try {
            pessoaController.cadastrarEstudante("", "123", "Básico");
        } catch (RuntimeException e) {
            System.out.println("Bloqueado: " + e.getMessage());
        }
    }
    
}
