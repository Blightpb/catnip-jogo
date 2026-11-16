package jogo;

/**
 * INTERFACE: define um contrato. Qualquer coisa que possa colidir com outro
 * elemento do jogo precisa saber responder se colidiu ou nao.
 */
public interface Colidivel {

      /** Retorna <code>true</code> se este elemento colidiu com o elemento informado. */
    boolean colideCom(ElementoDoJogo outro);
}
