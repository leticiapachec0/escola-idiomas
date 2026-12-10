/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Pichau
 */
public class Pessoa {
    protected int id;
    protected String nome;
    protected String cpf;

    // construtor usado ao CADASTRAR (ainda sem id)
    public Pessoa(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    // construtor usado ao LER do banco
    public Pessoa(int id, String nome, String cpf) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    // As subclasses SOBRESCREVEM estes metodos (polimorfismo)
    public String getTipo() {
        return "Pessoa";
    }

    public String getDetalhes() {
        return "";
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + cpf);
    }

    // o JComboBox usa o toString para mostrar o item
    @Override
    public String toString() {
        return nome;
    }
    
}
