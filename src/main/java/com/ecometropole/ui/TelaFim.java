package com.ecometropole.ui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import com.ecometropole.model.Jogador;
import com.ecometropole.util.Ranking;

/**
 * Tela de Game Over: mostra pontuacao final, registra no ranking e
 * exibe o top 5 atualizado.
 */
public class TelaFim extends JPanel {

    private final Jogo jogo;
    private final Jogador jogador;
    private final List<Ranking.Entrada> top;

    public TelaFim(Jogo jogo, Jogador jogador) {
        this.jogo = jogo;
        this.jogador = jogador;

        Ranking ranking = new Ranking();
        // Atualiza ranking e ja recebe o top 5 ordenado.
        this.top = ranking.adicionar(jogador.getNome(), jogador.getPontuacao());

        setPreferredSize(new Dimension(Jogo.LARGURA, Jogo.ALTURA));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        construir();
    }

    private void construir() {
        add(Box.createVerticalStrut(60));

        JLabel titulo = new JLabel("Fim de Jogo", SwingConstants.CENTER);
        titulo.setAlignmentX(CENTER_ALIGNMENT);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 48));
        titulo.setForeground(Color.WHITE);
        add(titulo);

        JLabel resumo = new JLabel(
                jogador.getNome() + " - Pontuacao final: " + jogador.getPontuacao(),
                SwingConstants.CENTER);
        resumo.setAlignmentX(CENTER_ALIGNMENT);
        resumo.setFont(new Font("SansSerif", Font.PLAIN, 22));
        resumo.setForeground(new Color(220, 255, 220));
        add(resumo);

        add(Box.createVerticalStrut(20));

        JLabel rankingTitulo = new JLabel("Ranking - Top 5", SwingConstants.CENTER);
        rankingTitulo.setAlignmentX(CENTER_ALIGNMENT);
        rankingTitulo.setFont(new Font("SansSerif", Font.BOLD, 24));
        rankingTitulo.setForeground(Color.WHITE);
        add(rankingTitulo);

        add(Box.createVerticalStrut(10));

        StringBuilder html = new StringBuilder("<html><div style='text-align:center;font-size:16px;color:white;'>");
        if (top.isEmpty()) {
            html.append("(Sem registros)");
        } else {
            for (int i = 0; i < top.size(); i++) {
                Ranking.Entrada e = top.get(i);
                html.append(String.format("%d. %s - %d<br>", i + 1, escapar(e.getNome()), e.getPontuacao()));
            }
        }
        html.append("</div></html>");
        JLabel listaRanking = new JLabel(html.toString(), SwingConstants.CENTER);
        listaRanking.setAlignmentX(CENTER_ALIGNMENT);
        add(listaRanking);

        add(Box.createVerticalStrut(30));

        JButton voltar = criarBotao("Voltar ao Menu", new Color(40, 130, 200));
        voltar.addActionListener(e -> jogo.mostrarMenu());
        add(voltar);

        add(Box.createVerticalStrut(15));

        JButton sair = criarBotao("Sair", new Color(180, 60, 60));
        sair.addActionListener(e -> System.exit(0));
        add(sair);
    }

    private JButton criarBotao(String texto, Color cor) {
        JButton b = new JButton(texto);
        b.setAlignmentX(CENTER_ALIGNMENT);
        b.setMaximumSize(new Dimension(220, 45));
        b.setFont(new Font("SansSerif", Font.BOLD, 18));
        b.setBackground(cor);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        return b;
    }

    private String escapar(String s) {
        return s.replace("<", "&lt;").replace(">", "&gt;");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        GradientPaint gp = new GradientPaint(0, 0, new Color(40, 20, 60),
                0, getHeight(), new Color(20, 60, 90));
        g2.setPaint(gp);
        g2.fillRect(0, 0, getWidth(), getHeight());
    }
}
