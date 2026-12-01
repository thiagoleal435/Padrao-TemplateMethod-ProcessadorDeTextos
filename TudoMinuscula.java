/**
 * Converte cada caractere do texto para minusculo usando o fluxo comum
 * definido por {@link ProcessadorTexto}.
 */
public final class TudoMinuscula extends ProcessadorTexto {

    @Override
    protected char converterCaractere(char caractere) {
        return Character.toLowerCase(caractere);
    }
}
