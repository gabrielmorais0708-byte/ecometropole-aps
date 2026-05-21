package com.ecometropole.ui;

import java.awt.CardLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;

import com.ecometropole.model.Jogador;

/**
 * JFrame principal. Gerencia a navegacao entre as telas (menu, jogo,
 * fim) usando um CardLayout.
 *
 * Boa pratica de POO: a Jogo apenas COORDENA, sem implementar regras
 * de gameplay - cada tela e responsavel pelo seu proprio
 * comportamento (Principio da Responsabilidade Unica).
 */
public class Jogo extends JFrame {

    public static final int LARGURA = 800;
    public static final int ALTURA = 600;

    public static final String CARD_MENU = "MENU";
    public static final String CARD_JOGO = "JOGO";
    public static final String CARD_FIM = "FIM";

    private final CardLayout cardLayout;
    private final JPanel container;

    public Jogo() {
        super("EcoMetropole - Reciclando a Cidade");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setSize(LARGURA, ALTURA);
        setLocationRelativeTo(null);

        this.cardLayout = new CardLayout();
        this.container = new JPanel(cardLayout);

        TelaMenu telaMenu = new TelaMenu(this);
        container.add(telaMenu, CARD_MENU);

        setContentPane(container);
        cardLayout.show(container, CARD_MENU);
    }

    /** Troca para a tela de jogo, iniciando uma nova partida. */
    public void iniciarPartida(String nomeJogador) {
        Jogador jogador = new Jogador(nomeJogador);
        // Remove tela de jogo anterior, se existir
        TelaJogo telaJogo = new TelaJogo(this, jogador);
        substituir(CARD_JOGO, telaJogo);
        cardLayout.show(container, CARD_JOGO);
        telaJogo.iniciar();
    }

    /** Mostra tela de game over com a pontuacao final. */
    public void mostrarFim(Jogador jogador) {
        TelaFim telaFim = new TelaFim(this, jogador);
        substituir(CARD_FIM, telaFim);
        cardLayout.show(container, CARD_FIM);
    }

    /** Volta ao menu inicial. */
    public void mostrarMenu() {
        TelaMenu telaMenu = new TelaMenu(this);
        substituir(CARD_MENU, telaMenu);
        cardLayout.show(container, CARD_MENU);
    }

    private void substituir(String nome, JPanel novo) {
        // Remove qualquer painel registrado anteriormente sob este nome
        for (var c : container.getComponents()) {
            if (nome.equals(c.getName())) {
                container.remove(c);
            }
        }
        novo.setName(nome);
        container.add(novo, nome);
    }
}
