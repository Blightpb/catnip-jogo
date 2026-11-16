package jogo;

/**
 * INTERFACE: contrato para quem precisa guardar dados e recupera-los depois
 * (o Placar usa isso para salvar as moedas em arquivo).
 */

/**
 * <b>INTERFACE:</b> contrato para qualquer classe que precise
 * <b>guardar dados e recuperá-los depois</b>.
 * <p>Ela só declara <i>o que</i> deve ser feito; cada classe que a implementa
 * decide <i>como</i>. No jogo, o <code>Placar</code> a usa para salvar as
 * moedas em arquivo, e a forma de armazenamento pode ser trocada sem alterar
 * o restante do código.</p>
 */
public interface Persistivel {

        /** Grava os dados para recuperação posterior. */
    void salvar();

    /** Recupera os dados gravados anteriormente. */
    void carregar();
}
