package com.ecometropole.model;

import java.awt.Color;
import java.awt.Graphics2D;

import com.ecometropole.model.Lixeira.Cor;

/**
 * HERANCA + POLIMORFISMO: garrafa de vidro verde.
 */
public class Vidro extends LixoReciclavel {

    public Vidro(double x, double y, double velocidade) {
        super(x, y, velocidade, 20, 40);
    }

    @Override
    public void desenhar(Graphics2D g) {
        int x = (int) getX();
        int y = (int) getY();
        // Corpo da garrafa
        g.setColor(new Color(40, 170, 70, 230));
        g.fillRoundRect(x + 2, y + 12, getLargura() - 4, getAltura() - 14, 6, 6);
        // Gargalo
        g.fillRect(x + getLargura() / 2 - 3, y + 4, 6, 10);
        // Tampinha
        g.setColor(new Color(80, 80, 80));
        g.fillRect(x + getLargura() / 2 - 4, y, 8, 5);
        // Reflexo
        g.setColor(new Color(255, 255, 255, 120));
        g.fillRect(x + 4, y + 16, 3, 14);
        // Contorno
        g.setColor(Color.DARK_GRAY);
        g.drawRoundRect(x + 2, y + 12, getLargura() - 4, getAltura() - 14, 6, 6);
    }

    @Override
    public Cor getCorCorreta() {
        return Cor.VERDE;
    }

    @Override
    public String getNome() {
        return "Vidro";
    }
}
