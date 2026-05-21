package com.ecometropole.model;

/**
 * HERANCA: estende Item, mas continua ABSTRATA porque o "lixo reciclavel"
 * generico ainda nao sabe que forma/cor ele tem - quem decide sao as
 * subclasses concretas (Papel, Plastico, Vidro, Metal).
 *
 * ABSTRACAO: representa qualquer lixo que pode ser reciclado em uma das
 * lixeiras coloridas.
 */
public abstract class LixoReciclavel extends Item {

    protected LixoReciclavel(double x, double y, double velocidade, int largura, int altura) {
        super(x, y, velocidade, largura, altura);
    }
}
