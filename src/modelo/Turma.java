/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Pichau
 */

// ENTIDADE PRINCIPAL do sistema

public class Turma {
    private int id;
    private String idioma;
    private String nivel;
    private String horario;
    private int capacidade;
    private int vagasOcupadas;
    private Professor professor;

    // construtor usado ao CADASTRAR uma turma nova 
    public Turma(String idioma, String nivel, String horario, int capacidade, Professor professor) {
        this.idioma = idioma;
        this.nivel = nivel;
        this.horario = horario;
        this.capacidade = capacidade;
        this.professor = professor;
        this.vagasOcupadas = 0;
    }

    // construtor usado ao LER do banco
    public Turma(int id, String idioma, String nivel, String horario,
                 int capacidade, int vagasOcupadas, Professor professor) {
        this.id = id;
        this.idioma = idioma;
        this.nivel = nivel;
        this.horario = horario;
        this.capacidade = capacidade;
        this.vagasOcupadas = vagasOcupadas;
        this.professor = professor;
    }

    // a turma fica "ocupada" quando todas as vagas foram preenchidas
    public boolean isLotada() {
        return vagasOcupadas >= capacidade;
    }

    public String getSituacao() {
        if (isLotada()) {
            return "Lotada";
        }
        return "Aberta";
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }

    public int getVagasOcupadas() {
        return vagasOcupadas;
    }

    public void setVagasOcupadas(int vagasOcupadas) {
        this.vagasOcupadas = vagasOcupadas;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    @Override
    public String toString() {
        return idioma + " - " + nivel + " (" + horario + ")";
    }
    
}
