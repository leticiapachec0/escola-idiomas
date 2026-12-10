/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Pichau
 */
public class Estudante extends Pessoa {
     private String nivel; // Básico, Intermediário ou Avançado

    public Estudante(String nome, String cpf, String nivel) {
        super(nome, cpf);
        this.nivel = nivel;
    }

    public Estudante(int id, String nome, String cpf, String nivel) {
        super(id, nome, cpf);
        this.nivel = nivel;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    @Override
    public String getTipo() {
        return "Estudante";
    }

    @Override
    public String getDetalhes() {
        return "Nível: " + nivel;
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Nível: " + nivel);
    }
    
}
