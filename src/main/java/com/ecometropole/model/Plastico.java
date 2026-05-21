package com.ecometropole.model;

import java.awt.Color;
import java.awt.Graphics2D;

import com.ecometropole.model.Lixeira.Cor;

/**
 * HERANCA: Plastico estende LixoReciclavel.
 * POLIMORFISMO: implementacao especifica de desenhar() / getCorCorreta().
 */
public class Plastico extends LixoReciclavel {

    public Plastico(double x, double y, double velocidade) {
        super(x, y, velocidade, 22, 38);
    }

    @Override
    public void desenhar(Graphics2D g) {
        int x = (int) getX();
        int y = (int) getY();
        // Garrafa PET estilizada
        g.setColor(new Color(170, 220, 255, 220));
        g.fillRoundRect(x + 2, y + 10, getLargura() - 4, getAltura() - 12, 8, 8);
        // Gargalo
        g.setColor(new Color(220, 230, 240));
        g.fillRect(x + getLargura() / 2 - 4, y + 2, 8, 10);
        // Tampa vermelha
        g.setColor(new Color(220, 50, 50));
        g.fillRect(x + getLargura() / 2 - 5, y, 10, 4);
        // Contorno
        g.setColor(Color.DARK_GRAY);
        g.drawRoundRect(x + 2, y + 10, getLargura() - 4, getAltura() - 12, 8, 8);
    }

    @Override
    public Cor getCorCorreta() {
        return Cor.VERMELHO;
    }

    @Override
    public String getNome() {
        return "Plastico";
    }
}
