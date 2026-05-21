package com.ecometropole.model;

import java.awt.Color;
import java.awt.Graphics2D;

import com.ecometropole.model.Lixeira.Cor;

/**
 * HERANCA: LixoToxico estende Item DIRETAMENTE (nao passa por
 * LixoReciclavel), pois nao pertence a nenhuma categoria reciclavel
 * por cor - ele sempre prejudica o jogador, independentemente da
 * lixeira selecionada.
 *
 * POLIMORFISMO: implementacao propria de desenhar() e getCorCorreta().
 * O metodo getCorCorreta() retorna null, sinalizando que NAO ha cor
 * correta para esse item. O codigo de gameplay trata esse caso como
 * "perder vida" sempre que for coletado.
 */
public class LixoToxico extends Item {

    public LixoToxico(double x, double y, double velocidade) {
        super(x, y, velocidade, 30, 36);
    }

    @Override
    public void desenhar(Graphics2D g) {
        int x = (int) getX();
        int y = (int) getY();
        // Tambor de residuos toxicos (laranja escuro)
        g.setColor(new Color(140, 50, 30));
        g.fillRect(x, y + 4, getLargura(), getAltura() - 8);
        g.setColor(new Color(90, 30, 20));
        g.fillOval(x, y, getLargura(), 8);
        g.fillOval(x, y + getAltura() - 8, getLargura(), 8);

        // Simbolo de risco biologico simplificado
        g.setColor(new Color(255, 230, 0));
        int cx = x + getLargura() / 2;
        int cy = y + getAltura() / 2;
        g.fillOval(cx - 8, cy - 8, 16, 16);
        g.setColor(Color.BLACK);
        g.drawOval(cx - 8, cy - 8, 16, 16);
        // X de aviso
        g.drawLine(cx - 5, cy - 5, cx + 5, cy + 5);
        g.drawLine(cx + 5, cy - 5, cx - 5, cy + 5);
    }

    @Override
    public Cor getCorCorreta() {
        // Nao existe cor correta - lixo toxico nunca deve ser coletado.
        return null;
    }

    @Override
    public String getNome() {
        return "Lixo Toxico";
    }
}
