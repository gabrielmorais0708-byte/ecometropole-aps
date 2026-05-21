package com.ecometropole;

import javax.swing.SwingUtilities;

import com.ecometropole.ui.Jogo;

/**
 * Ponto de entrada da aplicacao.
 * Inicia a JFrame principal na Event Dispatch Thread do Swing.
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Jogo jogo = new Jogo();
            jogo.setVisible(true);
        });
    }
}
