/**
 * Converte cada caractere do texto para maiusculo usando o fluxo comum
 * definido por {@link ProcessadorTexto}.
 */
public final class TudoMaiuscula extends ProcessadorTexto {

    @Override
    protected char converterCaractere(char caractere) {
        return Character.toUpperCase(caractere);
    }
}
