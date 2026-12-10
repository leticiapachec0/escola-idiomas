/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.time.LocalDate;

/**
 *
 * @author Pichau
 */

// OPERACAO que liga Estudante e Turma, com data 

public class Matricula {
    
    private int id;
    private Estudante estudante;
    private Turma turma;
    private LocalDate dataMatricula;
    private LocalDate dataEncerramento; // fica null enquanto a matricula esta ativa

    // construtor usado ao REGISTRAR uma matricula nova
    public Matricula(Estudante estudante, Turma turma, LocalDate dataMatricula) {
        this.estudante = estudante;
        this.turma = turma;
        this.dataMatricula = dataMatricula;
    }

    // construtor usado ao LER do banco
    public Matricula(int id, Estudante estudante, Turma turma,
                     LocalDate dataMatricula, LocalDate dataEncerramento) {
        this.id = id;
        this.estudante = estudante;
        this.turma = turma;
        this.dataMatricula = dataMatricula;
        this.dataEncerramento = dataEncerramento;
    }

    public boolean isAtiva() {
        return dataEncerramento == null;
    }

    public String getSituacao() {
        if (isAtiva()) {
            return "Ativa";
        }
        return "Encerrada";
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Estudante getEstudante() {
        return estudante;
    }

    public void setEstudante(Estudante estudante) {
        this.estudante = estudante;
    }

    public Turma getTurma() {
        return turma;
    }

    public void setTurma(Turma turma) {
        this.turma = turma;
    }

    public LocalDate getDataMatricula() {
        return dataMatricula;
    }

    public void setDataMatricula(LocalDate dataMatricula) {
        this.dataMatricula = dataMatricula;
    }

    public LocalDate getDataEncerramento() {
        return dataEncerramento;
    }

    public void setDataEncerramento(LocalDate dataEncerramento) {
        this.dataEncerramento = dataEncerramento;
    }
    
}
