package com.ecometropole.ui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.Timer;

import com.ecometropole.model.Item;
import com.ecometropole.model.Jogador;
import com.ecometropole.model.Lixeira;
import com.ecometropole.model.Lixeira.Cor;
import com.ecometropole.model.LixoToxico;
import com.ecometropole.model.Metal;
import com.ecometropole.model.Papel;
import com.ecometropole.model.Plastico;
import com.ecometropole.model.Vidro;

/**
 * Tela principal do gameplay.
 *
 * Demonstracoes de POO:
 * - POLIMORFISMO: trabalha com uma List<Item>; chama item.desenhar(g)
 *   e item.getCorCorreta() sem conhecer o tipo concreto. As subclasses
 *   (Papel, Plastico, Vidro, Metal, LixoToxico) decidem o comportamento.
 * - ENCAPSULAMENTO: jogador e lixeira sao manipulados via getters/setters.
 * - ABSTRACAO: o loop de jogo enxerga apenas o conceito "Item".
 */
public class TelaJogo extends JPanel {

    private static final int FPS = 60;
    private static final int INTERVALO_LOOP_MS = 1000 / FPS;
    private static final int INTERVALO_SPAWN_MS = 900;
    private static final int INTERVALO_DICAS_MS = 30_000;
    private static final int VELOCIDADE_LIXEIRA = 8;
    private static final double VELOCIDADE_INICIAL_ITENS = 2.5;
    private static final double INCREMENTO_VELOCIDADE = 0.4;

    private static final String[] DICAS = {
            "Uma garrafa PET demora 400 anos para se decompor.",
            "O Brasil recicla apenas 4% do seu lixo.",
            "Reciclar 1 tonelada de papel poupa 22 arvores.",
            "Pilhas e baterias sao lixo toxico - nunca jogue no lixo comum!",
            "O vidro pode ser reciclado infinitas vezes sem perda de qualidade.",
            "Reciclar aluminio economiza 95% da energia para produzir do zero.",
            "Cada brasileiro produz cerca de 1 kg de lixo por dia.",
            "Separar o lixo em casa e o primeiro passo para uma cidade limpa."
    };

    private final Jogo jogo;
    private final Jogador jogador;
    private final Lixeira lixeira;
    private final List<Item> itens = new ArrayList<>();
    private final Random random = new Random();

    private Timer timerLoop;
    private Timer timerSpawn;
    private Timer timerDicas;

    private double velocidadeAtual = VELOCIDADE_INICIAL_ITENS;
    private int proximoLimiarVelocidade = 50;
    private String dicaAtual = "Bem-vindo! Use as setas e ESPACO.";
    private long dicaAteMs = 0L;

    public TelaJogo(Jogo jogo, Jogador jogador) {
        this.jogo = jogo;
        this.jogador = jogador;
        this.lixeira = new Lixeira(Jogo.LARGURA / 2 - Lixeira.LARGURA / 2,
                Jogo.ALTURA - Lixeira.ALTURA - 30);

        setPreferredSize(new Dimension(Jogo.LARGURA, Jogo.ALTURA));
        setBackground(new Color(10, 30, 60));
        setFocusable(true);

        configurarTeclado();
    }

    private void configurarTeclado() {
        var im = getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        var am = getActionMap();

        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_LEFT, 0), "moverEsq");
        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_RIGHT, 0), "moverDir");
        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_A, 0), "moverEsq");
        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_D, 0), "moverDir");
        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_SPACE, 0), "ciclar");

        am.put("moverEsq", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) {
                lixeira.mover(-VELOCIDADE_LIXEIRA, Jogo.LARGURA);
            }
        });
        am.put("moverDir", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) {
                lixeira.mover(VELOCIDADE_LIXEIRA, Jogo.LARGURA);
            }
        });
        am.put("ciclar", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) {
                lixeira.ciclarCor();
            }
        });
    }

    public void iniciar() {
        requestFocusInWindow();

        timerLoop = new Timer(INTERVALO_LOOP_MS, e -> tick());
        timerSpawn = new Timer(INTERVALO_SPAWN_MS, e -> spawnItem());
        timerDicas = new Timer(INTERVALO_DICAS_MS, e -> trocarDica());

        // Mostra uma primeira dica imediatamente
        trocarDica();

        timerLoop.start();
        timerSpawn.start();
        timerDicas.start();
    }

    private void parar() {
        if (timerLoop != null) timerLoop.stop();
        if (timerSpawn != null) timerSpawn.stop();
        if (timerDicas != null) timerDicas.stop();
    }

    /** Avanco de um frame do jogo. */
    private void tick() {
        // POLIMORFISMO: atualiza qualquer Item, independentemente do tipo concreto.
        Iterator<Item> it = itens.iterator();
        while (it.hasNext()) {
            Item item = it.next();
            item.atualizar();

            if (lixeira.colideCom(item)) {
                tratarColeta(item);
                it.remove();
                continue;
            }
            if (item.getY() > Jogo.ALTURA) {
                // Caiu sem ser pego - sem penalidade conforme regra.
                it.remove();
            }
        }

        repaint();

        if (!jogador.estaVivo()) {
            parar();
            jogo.mostrarFim(jogador);
        }
    }

    private void tratarColeta(Item item) {
        Cor correta = item.getCorCorreta();
        if (correta == null) {
            // Lixo toxico: sempre tira vida.
            jogador.perderVida();
            mostrarDica("Cuidado! " + item.getNome() + " e perigoso!");
            return;
        }
        if (correta == lixeira.getCorAtual()) {
            jogador.adicionarPontos(10);
            verificarAumentoVelocidade();
        } else {
            jogador.perderVida();
        }
    }

    private void verificarAumentoVelocidade() {
        if (jogador.getPontuacao() >= proximoLimiarVelocidade) {
            velocidadeAtual += INCREMENTO_VELOCIDADE;
            proximoLimiarVelocidade += 50;
        }
    }

    private void spawnItem() {
        int x = 20 + random.nextInt(Jogo.LARGURA - 60);
        // ~20% de chance de ser lixo toxico.
        int sorteio = random.nextInt(10);
        Item novo;
        if (sorteio < 2) {
            novo = new LixoToxico(x, -40, velocidadeAtual);
        } else {
            int tipo = random.nextInt(4);
            novo = switch (tipo) {
                case 0 -> new Papel(x, -40, velocidadeAtual);
                case 1 -> new Plastico(x, -40, velocidadeAtual);
                case 2 -> new Vidro(x, -40, velocidadeAtual);
                default -> new Metal(x, -40, velocidadeAtual);
            };
        }
        itens.add(novo);
    }

    private void trocarDica() {
        dicaAtual = DICAS[random.nextInt(DICAS.length)];
        // Mantem visivel por 6 segundos com destaque, depois fica de baixa
        dicaAteMs = System.currentTimeMillis() + 6000;
    }

    private void mostrarDica(String texto) {
        dicaAtual = texto;
        dicaAteMs = System.currentTimeMillis() + 3000;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        desenharFundo(g2);
        desenharItens(g2);
        lixeira.desenhar(g2);
        desenharHud(g2);
        desenharDica(g2);

        g2.dispose();
    }

    private void desenharFundo(Graphics2D g2) {
        GradientPaint gp = new GradientPaint(0, 0, new Color(15, 40, 80),
                0, getHeight(), new Color(40, 110, 60));
        g2.setPaint(gp);
        g2.fillRect(0, 0, getWidth(), getHeight());

        // Predios estilizados no fundo
        g2.setColor(new Color(10, 25, 45));
        int baseY = getHeight() - 130;
        int[] alturas = { 70, 110, 80, 140, 90, 120, 100, 130, 85, 105 };
        int w = getWidth() / alturas.length;
        for (int i = 0; i < alturas.length; i++) {
            g2.fillRect(i * w, baseY - alturas[i] + 80, w - 4, alturas[i]);
        }

        // "Chao"
        g2.setColor(new Color(50, 100, 50));
        g2.fillRect(0, getHeight() - 50, getWidth(), 50);
    }

    private void desenharItens(Graphics2D g2) {
        // POLIMORFISMO em acao: desenhar() comporta-se diferente por tipo.
        for (Item item : itens) {
            item.desenhar(g2);
        }
    }

    private void desenharHud(Graphics2D g2) {
        // Barra superior
        g2.setColor(new Color(0, 0, 0, 170));
        g2.fillRect(0, 0, getWidth(), 50);
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("SansSerif", Font.BOLD, 16));

        String pontos = "Pontuacao: " + jogador.getPontuacao();
        String vidas = "Vidas: " + jogador.getVidas();
        String cor = "Cor da lixeira: " + lixeira.getCorAtual().getDescricao();

        g2.drawString(pontos, 15, 30);
        g2.drawString(vidas, 220, 30);

        // Indicador colorido da lixeira atual
        int boxX = 380;
        g2.setColor(lixeira.getCorAtual().getAwtColor());
        g2.fillRect(boxX, 15, 20, 20);
        g2.setColor(Color.WHITE);
        g2.drawRect(boxX, 15, 20, 20);
        g2.drawString(cor, boxX + 30, 30);
    }

    private void desenharDica(Graphics2D g2) {
        if (System.currentTimeMillis() > dicaAteMs && dicaAtual == null) {
            return;
        }
        if (dicaAtual == null) return;
        boolean destacada = System.currentTimeMillis() < dicaAteMs;
        int alpha = destacada ? 220 : 120;
        g2.setColor(new Color(255, 255, 200, alpha));
        g2.fillRoundRect(20, 60, getWidth() - 40, 32, 12, 12);
        g2.setColor(Color.BLACK);
        g2.setFont(new Font("SansSerif", Font.ITALIC, 14));
        g2.drawString("Voce sabia? " + dicaAtual, 35, 80);
    }
}
