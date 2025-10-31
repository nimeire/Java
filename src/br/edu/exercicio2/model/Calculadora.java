package br.edu.exercicio2.model;

public class Calculadora {

	private String nome;

    // Construtor
    public Calculadora(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    // --- Método somar() sobrecarregado ---

    // 1) dois inteiros
    public int somar(int a, int b) {
        return a + b;
    }

    // 2) três inteiros
    public int somar(int a, int b, int c) {
        return a + b + c;
    }

    // 3) dois doubles
    public double somar(double a, double b) {
        return a + b;
    }
}

