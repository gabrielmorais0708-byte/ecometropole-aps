package com.ecometropole.model;

import java.awt.Color;
import java.awt.Graphics2D;

import com.ecometropole.model.Lixeira.Cor;

/**
 * HERANCA + POLIMORFISMO: lata de metal amarela.
 */
public class Metal extends LixoReciclavel {

    public Metal(double x, double y, double velocidade) {
        super(x, y, velocidade, 26, 34);
    }

    @Override
    public void desenhar(Graphics2D g) {
        int x = (int) getX();
        int y = (int) getY();
        // Corpo cilindrico (latinha)
        g.setColor(new Color(240, 200, 30));
        g.fillRect(x, y + 4, getLargura(), getAltura() - 8);
        // Topo e fundo
        g.setColor(new Color(200, 160, 20));
        g.fillOval(x, y, getLargura(), 8);
        g.fillOval(x, y + getAltura() - 8, getLargura(), 8);
        // Reflexo
        g.setColor(new Color(255, 255, 255, 140));
        g.fillRect(x + 4, y + 8, 3, getAltura() - 16);
        // Contorno
        g.setColor(Color.DARK_GRAY);
        g.drawRect(x, y + 4, getLargura(), getAltura() - 8);
    }

    @Override
    public Cor getCorCorreta() {
        return Cor.AMARELO;
    }

    @Override
    public String getNome() {
        return "Metal";
    }
}
