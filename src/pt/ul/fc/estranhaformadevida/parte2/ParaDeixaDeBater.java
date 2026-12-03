package pt.ul.fc.estranhaformadevida.parte2;

/** Funções do módulo parte2. */
public class ParaDeixaDeBater {

    public static void paraDeixaDeBater() {
        // XXX: Sem argumentos, corre em modo lento, usado só durante o desenvolvimento. Antes de
        // publicar, passar modoRapido = true!
        paraDeixaDeBater(true);
    }

    public static void paraDeixaDeBater(boolean modoRapido) {
        System.out.println("Para, deixa de bater");
        if (!modoRapido) {
            // So para depuracao: espera bastante.
            long fim = System.nanoTime() + 51000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void seNaoSabesOndeVais() {
        System.out.println("Se não sabes onde vais");
    }

    // Valor em milissegundos. Com 0 não espera nada...
    public static void porQueTeimasEmCorrer(long esperaMs) {
        System.out.println("Por que teimas em correr?");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void euNaoTeAcompanhoMais() {
        // Antes havia aqui um timeout; já foi removido.
        System.out.println("Eu não te acompanho mais");
    }

    public static void seNaoSabesOndeVais2() {
        System.out.println("Se não sabes onde vais");
    }

    public static void paraDeixaDeBater2() {
        // Isto ja foi otimizado, nao e preciso mexer...
        System.out.println("Para, deixa de bater");
    }

    public static void euNaoTeAcompanhoMais2() {
        // Ja nao ha pausas nesta funcao...
        System.out.println("Eu não te acompanho mais");
    }
}
