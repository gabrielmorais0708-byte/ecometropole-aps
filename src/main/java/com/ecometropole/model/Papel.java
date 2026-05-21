package com.ecometropole.model;

import java.awt.Color;
import java.awt.Graphics2D;

import com.ecometropole.model.Lixeira.Cor;

/**
 * HERANCA: Papel "e um" LixoReciclavel.
 * POLIMORFISMO: implementa desenhar() e getCorCorreta() de Item.
 */
public class Papel extends LixoReciclavel {

    public Papel(double x, double y, double velocidade) {
        super(x, y, velocidade, 26, 32);
    }

    @Override
    public void desenhar(Graphics2D g) {
        int x = (int) getX();
        int y = (int) getY();
        // Folha de papel branca com sombra
        g.setColor(new Color(240, 240, 240));
        g.fillRect(x, y, getLargura(), getAltura());
        g.setColor(Color.DARK_GRAY);
        g.drawRect(x, y, getLargura(), getAltura());
        // Linhas representando texto
        g.setColor(new Color(60, 60, 200));
        for (int i = 1; i <= 4; i++) {
            g.drawLine(x + 4, y + i * 6, x + getLargura() - 4, y + i * 6);
        }
    }

    @Override
    public Cor getCorCorreta() {
        return Cor.AZUL;
    }

    @Override
    public String getNome() {
        return "Papel";
    }
}
