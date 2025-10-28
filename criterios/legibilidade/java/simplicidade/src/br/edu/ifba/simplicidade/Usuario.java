package br.edu.ifba.simplicidade;

public class Usuario {

    private String nome;
    private int idade;

    public Usuario() {
        this.nome = null;
        this.idade = 0;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void comemorarAniversario() {
        this.idade++;
    }

    @Override
    public String toString() {
        return "nome: " + nome + ", idade: " + idade;
    }

}
