package com.ecometropole.util;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Persiste e recupera o ranking top 5 em "ranking.txt", no diretorio
 * atual de execucao do jogo.
 *
 * ENCAPSULAMENTO: a classe interna Entrada esconde os campos atras
 * de getters; a leitura/escrita do arquivo fica encapsulada aqui.
 */
public class Ranking {

    public static final int LIMITE = 5;
    private static final String ARQUIVO = "ranking.txt";

    /** Representa uma linha do ranking. */
    public static class Entrada {
        private final String nome;
        private final int pontuacao;

        public Entrada(String nome, int pontuacao) {
            this.nome = nome;
            this.pontuacao = pontuacao;
        }

        public String getNome() {
            return nome;
        }

        public int getPontuacao() {
            return pontuacao;
        }
    }

    private final Path caminho;

    public Ranking() {
        this.caminho = Paths.get(ARQUIVO);
    }

    /** Le o arquivo ranking.txt e devolve a lista ordenada (maior pontuacao primeiro). */
    public List<Entrada> carregar() {
        List<Entrada> lista = new ArrayList<>();
        if (!Files.exists(caminho)) {
            return lista;
        }
        try (BufferedReader reader = Files.newBufferedReader(caminho, StandardCharsets.UTF_8)) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                linha = linha.trim();
                if (linha.isEmpty()) {
                    continue;
                }
                int sep = linha.lastIndexOf(';');
                if (sep <= 0 || sep >= linha.length() - 1) {
                    continue;
                }
                String nome = linha.substring(0, sep).trim();
                String pontoStr = linha.substring(sep + 1).trim();
                try {
                    int pontos = Integer.parseInt(pontoStr);
                    lista.add(new Entrada(nome, pontos));
                } catch (NumberFormatException ignored) {
                    // pula linhas mal formatadas
                }
            }
        } catch (IOException e) {
            System.err.println("Falha ao ler ranking: " + e.getMessage());
        }
        lista.sort(Comparator.comparingInt(Entrada::getPontuacao).reversed());
        return lista;
    }

    /**
     * Adiciona uma nova entrada e mantem apenas o top 5, gravando de volta no arquivo.
     * Retorna a lista ja atualizada e ordenada.
     */
    public List<Entrada> adicionar(String nome, int pontuacao) {
        List<Entrada> lista = carregar();
        lista.add(new Entrada(nome, pontuacao));
        lista.sort(Comparator.comparingInt(Entrada::getPontuacao).reversed());
        if (lista.size() > LIMITE) {
            lista = new ArrayList<>(lista.subList(0, LIMITE));
        }
        salvar(lista);
        return lista;
    }

    private void salvar(List<Entrada> lista) {
        try (BufferedWriter writer = Files.newBufferedWriter(caminho, StandardCharsets.UTF_8)) {
            for (Entrada e : lista) {
                writer.write(e.getNome().replace(';', ',') + ";" + e.getPontuacao());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Falha ao salvar ranking: " + e.getMessage());
        }
    }
}
