import java.util.Objects;

/**
 * Define o fluxo comum de conversao de texto pelo padrao Template Method.
 *
 * <p>As etapas de extracao, conversao e montagem sao executadas nesta ordem;
 * subclasses personalizam somente a conversao de cada caractere.</p>
 */
public abstract class ProcessadorTexto {

    /**
     * Aplica o fluxo de conversao definido pela classe base.
     *
     * @param entrada texto que sera convertido
     * @return texto com os caracteres convertidos
     * @throws NullPointerException se a entrada for nula
     */
    public final String converterTexto(String entrada) {
        char[] caracteres = extrairCaracteres(entrada);
        char[] caracteresConvertidos = converterCaracteres(caracteres);
        return juntarCaracteres(caracteresConvertidos);
    }

    private char[] extrairCaracteres(String texto) {
        return Objects.requireNonNull(texto, "O texto de entrada nao pode ser nulo")
                .toCharArray();
    }

    private char[] converterCaracteres(char[] caracteres) {
        char[] caracteresConvertidos = new char[caracteres.length];
        for (int indice = 0; indice < caracteres.length; indice++) {
            caracteresConvertidos[indice] = converterCaractere(caracteres[indice]);
        }
        return caracteresConvertidos;
    }

    private String juntarCaracteres(char[] caracteres) {
        return new String(caracteres);
    }

    /**
     * Personaliza a conversao de um caractere sem alterar o fluxo do algoritmo.
     *
     * @param caractere unidade de texto a ser convertida
     * @return caractere convertido
     */
    protected abstract char converterCaractere(char caractere);
}
