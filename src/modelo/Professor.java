/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Pichau
 */
public class Professor extends Pessoa {
    private String idioma; // idioma que o professor ensina

    public Professor(String nome, String cpf, String idioma) {
        super(nome, cpf);
        this.idioma = idioma;
    }

    public Professor(int id, String nome, String cpf, String idioma) {
        super(id, nome, cpf);
        this.idioma = idioma;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    @Override
    public String getTipo() {
        return "Professor";
    }

    @Override
    public String getDetalhes() {
        return "Ensina: " + idioma;
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Idioma que ensina: " + idioma);
    }
    
}
