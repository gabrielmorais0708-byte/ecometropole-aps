package com.ecometropole.model;

/**
 * Representa o jogador.
 *
 * ENCAPSULAMENTO: todos os atributos sao privados e o acesso e feito
 * exclusivamente por getters/setters, controlando a integridade do estado
 * (por exemplo, vidas nunca fica negativa, pontuacao nunca fica negativa).
 */
public class Jogador {
    // ENCAPSULAMENTO: campos privados, invisiveis fora da classe.
    private String nome;
    private int pontuacao;
    private int vidas;

    public Jogador(String nome) {
        this.nome = (nome == null || nome.isBlank()) ? "Jogador" : nome;
        this.pontuacao = 0;
        this.vidas = 3;
    }

    // ENCAPSULAMENTO: getters/setters controlam o acesso.
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getPontuacao() {
        return pontuacao;
    }

    public void setPontuacao(int pontuacao) {
        this.pontuacao = Math.max(0, pontuacao);
    }

    public void adicionarPontos(int pontos) {
        this.pontuacao = Math.max(0, this.pontuacao + pontos);
    }

    public int getVidas() {
        return vidas;
    }

    public void setVidas(int vidas) {
        this.vidas = Math.max(0, vidas);
    }

    public void perderVida() {
        if (this.vidas > 0) {
            this.vidas--;
        }
    }

    public boolean estaVivo() {
        return this.vidas > 0;
    }
}
