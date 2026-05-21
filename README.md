# EcoMetropole - Reciclando a Cidade

Jogo educativo em Java Swing desenvolvido como trabalho de Programacao Orientada a Objetos.
O tema e a educacao ambiental em metropoles: o jogador controla uma lixeira colorida que
precisa receber, na cor certa, papel, plastico, vidro e metal que caem do topo da tela -
e desviar do lixo toxico.

## Tema e proposta educativa

O Brasil recicla pouco do seu lixo urbano e cada cidadao gera cerca de 1 kg de residuos
por dia. O jogo simula, de forma simples, a separacao seletiva: o jogador precisa decidir
a cor da lixeira a cada item que cai. Durante a partida, mensagens educativas curtas sao
exibidas a cada 30 segundos com curiosidades sobre tempo de decomposicao, reciclagem e
seu impacto ambiental.

## Pilares de POO demonstrados

O codigo esta comentado indicando ONDE cada pilar de POO aparece:

- **Abstracao**: a classe `Item` e abstrata e define os contratos `desenhar(Graphics g)` e
  `getCorCorreta()`. O `LixoReciclavel` tambem e abstrato.
- **Encapsulamento**: `Jogador`, `Lixeira`, `Item` e `Ranking` mantem todos os atributos
  privados, com acesso por getters/setters que controlam invariantes (ex.: vidas nao
  fica negativa).
- **Heranca**: `Papel`, `Plastico`, `Vidro` e `Metal` estendem `LixoReciclavel`, que por
  sua vez estende `Item`. `LixoToxico` estende `Item` diretamente.
- **Polimorfismo**: o loop de gameplay opera sobre uma `List<Item>` e chama
  `item.desenhar(...)` / `item.getCorCorreta()` sem conhecer o tipo concreto. Cada
  subclasse fornece seu desenho proprio e a cor correta da lixeira.

## Controles

- Setas esquerda/direita (ou `A`/`D`) - mover a lixeira
- Barra de espaco - ciclar a cor da lixeira (Azul -> Vermelho -> Verde -> Amarelo)
- Coletar item na cor certa: **+10 pontos**
- Coletar item na cor errada: **-1 vida**
- Coletar lixo toxico: **-1 vida** (independente da cor)
- Deixar o item cair: sem penalidade
- Velocidade dos itens aumenta a cada 50 pontos
- 3 vidas. Game Over quando vidas chegam a zero

## Como compilar e rodar

Pre-requisitos:

- Java 21 (JDK)
- Maven 3.9+

### Compilar

```bash
mvn clean package
```

O Maven Shade Plugin gera um JAR executavel standalone em `target/ecometropole.jar`.

### Rodar via Maven

```bash
mvn -q exec:java -Dexec.mainClass=com.ecometropole.Main
```

### Rodar o JAR gerado

```bash
java -jar target/ecometropole.jar
```

O ranking e gravado no arquivo `ranking.txt` no diretorio atual de execucao do jogo.

## Estrutura do projeto

```
src/main/java/com/ecometropole/
  Main.java                 # ponto de entrada
  ui/
    Jogo.java               # JFrame principal, CardLayout entre telas
    TelaMenu.java           # menu inicial (botoes Jogar/Sair)
    TelaJogo.java           # gameplay (Timer do Swing, HUD, dicas)
    TelaFim.java            # game over com ranking top 5
  model/
    Jogador.java            # nome, pontuacao, vidas (encapsulamento)
    Lixeira.java            # posicao + enum de cores
    Item.java               # CLASSE ABSTRATA com desenhar()/getCorCorreta()
    LixoReciclavel.java     # ABSTRATA, estende Item
    Papel.java              # azul
    Plastico.java           # vermelho
    Vidro.java              # verde
    Metal.java              # amarelo
    LixoToxico.java         # estende Item diretamente; sempre tira vida
  util/
    Ranking.java            # le/escreve top 5 em ranking.txt
```

## Observacoes

- Janela fixa em 800x600.
- Apenas Java Swing puro (sem libs externas): formas e cores sao desenhadas com
  `Graphics2D`.
- O ranking persiste em `ranking.txt` no diretorio onde o jogo for executado.
