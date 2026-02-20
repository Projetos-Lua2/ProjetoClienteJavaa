package br.com.fiap.entities;

public class Cliente {
    // visibilidade, tipo de dados e atributos

    private String nome;    // Rafael123
    private String cpf;     // 222.222.22-22
    private int idade;      // 41
    private double altura;  // 1.70

    //=====================================//
    // metodos setters (entrada)

    public void setNome(String nome){
        this.nome = nome;
    }
    public void setCpf(String cpf){
        this.cpf = cpf;
    }
    public void setIdade(int idade) {
        this.idade = idade;
    }
    public void setAltura(double altura) {
        this.altura = altura;
    }
    //=====================================//
    // metodos getters (retornar / exibir)
    public String getNome(){
        return this.nome;
    }
    public String getCpf(){
        return this.cpf;
    }
    public int getIdade() {
        return idade;
    }
    public double getAltura() {
        return altura;
    }
}