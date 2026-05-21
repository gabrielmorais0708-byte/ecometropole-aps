package com.ecometropole.ui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Tela de menu inicial: titulo, botoes Jogar/Sair e um pequeno texto
 * sobre o tema do jogo.
 */
public class TelaMenu extends JPanel {

    private final Jogo jogo;

    public TelaMenu(Jogo jogo) {
        this.jogo = jogo;
        setPreferredSize(new Dimension(Jogo.LARGURA, Jogo.ALTURA));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        construir();
    }

    private void construir() {
        add(Box.createVerticalStrut(120));

        JLabel titulo = new JLabel("EcoMetropole", SwingConstants.CENTER);
        titulo.setAlignmentX(CENTER_ALIGNMENT);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 56));
        titulo.setForeground(Color.WHITE);
        add(titulo);

        JLabel subtitulo = new JLabel("Reciclando a Cidade", SwingConstants.CENTER);
        subtitulo.setAlignmentX(CENTER_ALIGNMENT);
        subtitulo.setFont(new Font("SansSerif", Font.ITALIC, 24));
        subtitulo.setForeground(new Color(220, 255, 220));
        add(subtitulo);

        add(Box.createVerticalStrut(40));

        JLabel info = new JLabel(
                "<html><div style='text-align:center;width:600px;'>"
                        + "Mova a lixeira, cicle as cores e recicle corretamente.<br>"
                        + "Evite o lixo toxico! Aprenda enquanto joga.</div></html>",
                SwingConstants.CENTER);
        info.setAlignmentX(CENTER_ALIGNMENT);
        info.setFont(new Font("SansSerif", Font.PLAIN, 16));
        info.setForeground(Color.WHITE);
        add(info);

        add(Box.createVerticalStrut(50));

        JButton botaoJogar = criarBotao("Jogar", new Color(40, 170, 70));
        botaoJogar.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nome = JOptionPane.showInputDialog(
                        TelaMenu.this,
                        "Digite seu nome:",
                        "EcoMetropole",
                        JOptionPane.QUESTION_MESSAGE);
                if (nome == null) {
                    return; // jogador cancelou
                }
                nome = nome.trim();
                if (nome.isEmpty()) {
                    nome = "Jogador";
                }
                jogo.iniciarPartida(nome);
            }
        });
        add(botaoJogar);

        add(Box.createVerticalStrut(15));

        JButton botaoSair = criarBotao("Sair", new Color(180, 60, 60));
        botaoSair.addActionListener(e -> System.exit(0));
        add(botaoSair);
    }

    private JButton criarBotao(String texto, Color cor) {
        JButton b = new JButton(texto);
        b.setAlignmentX(CENTER_ALIGNMENT);
        b.setMaximumSize(new Dimension(220, 50));
        b.setFont(new Font("SansSerif", Font.BOLD, 20));
        b.setBackground(cor);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        return b;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Fundo em gradiente (ceu da metropole)
        GradientPaint gp = new GradientPaint(0, 0, new Color(20, 80, 140),
                0, getHeight(), new Color(40, 170, 80));
        g2.setPaint(gp);
        g2.fillRect(0, 0, getWidth(), getHeight());

        // Silhueta da cidade no rodape
        g2.setColor(new Color(15, 30, 50));
        int baseY = getHeight() - 80;
        int[] alturas = { 60, 100, 80, 130, 70, 110, 90, 140, 75, 95 };
        int w = getWidth() / alturas.length;
        for (int i = 0; i < alturas.length; i++) {
            g2.fillRect(i * w, baseY - alturas[i] + 80, w - 4, alturas[i]);
            // Janelinhas
            g2.setColor(new Color(255, 230, 100));
            for (int yj = baseY - alturas[i] + 90; yj < baseY + 70; yj += 14) {
                for (int xj = i * w + 5; xj < (i + 1) * w - 10; xj += 12) {
                    g2.fillRect(xj, yj, 4, 6);
                }
            }
            g2.setColor(new Color(15, 30, 50));
        }
    }
}
