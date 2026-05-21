package com.ecometropole.model;

import java.awt.Color;
import java.awt.Graphics2D;

/**
 * Lixeira controlada pelo jogador. Pode trocar de cor para coletar
 * o lixo correspondente.
 *
 * ENCAPSULAMENTO: posicao e cor sao privadas, acessadas via metodos.
 */
public class Lixeira {

    /** Cores possiveis da lixeira (e dos lixos reciclaveis correspondentes). */
    public enum Cor {
        AZUL(new Color(40, 110, 220), "AZUL (Papel)"),
        VERMELHO(new Color(220, 50, 50), "VERMELHO (Plastico)"),
        VERDE(new Color(40, 170, 70), "VERDE (Vidro)"),
        AMARELO(new Color(240, 200, 30), "AMARELO (Metal)");

        private final Color awtColor;
        private final String descricao;

        Cor(Color awtColor, String descricao) {
            this.awtColor = awtColor;
            this.descricao = descricao;
        }

        public Color getAwtColor() {
            return awtColor;
        }

        public String getDescricao() {
            return descricao;
        }
    }

    public static final int LARGURA = 80;
    public static final int ALTURA = 70;

    private int x;
    private final int y;
    private Cor corAtual;

    public Lixeira(int x, int y) {
        this.x = x;
        this.y = y;
        this.corAtual = Cor.AZUL;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public Cor getCorAtual() {
        return corAtual;
    }

    public void setCorAtual(Cor corAtual) {
        this.corAtual = corAtual;
    }

    /** Cicla para a proxima cor do enum. */
    public void ciclarCor() {
        Cor[] valores = Cor.values();
        this.corAtual = valores[(this.corAtual.ordinal() + 1) % valores.length];
    }

    public void mover(int delta, int larguraTela) {
        this.x = Math.max(0, Math.min(larguraTela - LARGURA, this.x + delta));
    }

    /** Verifica colisao com um Item (retangulos AABB). */
    public boolean colideCom(Item item) {
        int ix = (int) item.getX();
        int iy = (int) item.getY();
        int iw = item.getLargura();
        int ih = item.getAltura();
        return ix + iw >= x && ix <= x + LARGURA && iy + ih >= y && iy <= y + ALTURA;
    }

    public void desenhar(Graphics2D g) {
        // Corpo da lixeira pintado com a cor atual
        g.setColor(corAtual.getAwtColor());
        g.fillRoundRect(x, y, LARGURA, ALTURA, 12, 12);

        // Contorno escuro
        g.setColor(Color.BLACK);
        g.drawRoundRect(x, y, LARGURA, ALTURA, 12, 12);

        // Tampa
        g.setColor(corAtual.getAwtColor().darker());
        g.fillRoundRect(x - 5, y - 8, LARGURA + 10, 12, 8, 8);
        g.setColor(Color.BLACK);
        g.drawRoundRect(x - 5, y - 8, LARGURA + 10, 12, 8, 8);

        // Simbolo de reciclagem (triangulo de setas estilizado)
        g.setColor(Color.WHITE);
        int cx = x + LARGURA / 2;
        int cy = y + ALTURA / 2 + 4;
        int[] xs = { cx, cx - 14, cx + 14 };
        int[] ys = { cy - 14, cy + 8, cy + 8 };
        g.drawPolygon(xs, ys, 3);
    }
}
