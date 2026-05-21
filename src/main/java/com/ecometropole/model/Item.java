package com.ecometropole.model;

import java.awt.Graphics2D;

import com.ecometropole.model.Lixeira.Cor;

/**
 * ABSTRACAO: representa o conceito generico de "Item que cai do ceu".
 * Define a interface comum (posicao, velocidade, tamanho) e dois metodos
 * abstratos que cada subclasse deve implementar de forma especifica:
 *
 * - desenhar(Graphics2D): cada item se desenha de jeito proprio
 * - getCorCorreta(): cada item informa a cor da lixeira correta para ele
 *
 * HERANCA: serve como superclasse para LixoReciclavel e LixoToxico.
 * POLIMORFISMO: o gameplay manipula uma lista de Item e chama
 * item.desenhar(g) / item.getCorCorreta() sem saber o tipo concreto.
 */
public abstract class Item {

    // ENCAPSULAMENTO: estado interno protegido por getters/setters.
    private double x;
    private double y;
    private double velocidade;
    private final int largura;
    private final int altura;

    protected Item(double x, double y, double velocidade, int largura, int altura) {
        this.x = x;
        this.y = y;
        this.velocidade = velocidade;
        this.largura = largura;
        this.altura = altura;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getVelocidade() {
        return velocidade;
    }

    public void setVelocidade(double velocidade) {
        this.velocidade = velocidade;
    }

    public int getLargura() {
        return largura;
    }

    public int getAltura() {
        return altura;
    }

    /** Atualiza posicao vertical em funcao da velocidade. */
    public void atualizar() {
        this.y += velocidade;
    }

    // ABSTRACAO: contratos que toda subclasse precisa cumprir.
    public abstract void desenhar(Graphics2D g);

    public abstract Cor getCorCorreta();

    /** Nome amigavel para mensagens; pode ser sobrescrito. */
    public String getNome() {
        return getClass().getSimpleName();
    }
}
