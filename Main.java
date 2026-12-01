/**
 * Demonstra os processadores de texto em maiusculas e minusculas.
 */
public final class Main {

    private Main() {
        // Evita a criacao de instancias da classe de entrada do programa.
    }

    public static void main(String[] args) {
        String texto = "Template Method: Texto de Exemplo!";
        ProcessadorTexto maiusculas = new TudoMaiuscula();
        ProcessadorTexto minusculas = new TudoMinuscula();

        System.out.println("Texto original: " + texto);
        System.out.println("Em maiusculas: " + maiusculas.converterTexto(texto));
        System.out.println("Em minusculas: " + minusculas.converterTexto(texto));
    }
}
