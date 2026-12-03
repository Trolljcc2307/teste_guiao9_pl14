package pt.ul.fc.estranhaformadevida.parte1;

import pt.ul.fc.estranhaformadevida.parte2.ParaDeixaDeBater;

/** Funções do módulo parte1. */
public class QuemLheDariaOCondao {

    public static void quemLheDariaOCondao() {
        System.out.println("Quem lhe daria o condão?");
        // So espera em modo de depuracao (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 52 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        estranhaFormaDeVida();
        coracaoIndependente();
    }

    public static void estranhaFormaDeVida() {
        System.out.println("Estranha forma de vida");
    }

    public static void coracaoIndependente() {
        System.out.println("Coração independente");
        coracaoQueNaoComando();
        vivesPerdidoEntreAGente();
        teimosamenteSangrando();
    }

    public static void coracaoQueNaoComando() {
        System.out.println("Coração que não comando");
    }

    public static void vivesPerdidoEntreAGente() {
        System.out.println("Vives perdido entre a gente");
        // Este atraso serve para simular uma carga muito grande. E para apagar antes de correr a serio! Sem
        // isso, o programa fica super lento...
        long fim = System.nanoTime() + 5 * 1000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void teimosamenteSangrando() {
        System.out.println("Teimosamente sangrando");
        // Espera desligada (0 ms).
        coracaoIndependente2(0);
    }

    // Tempo a esperar, em ms (0 para não esperar).
    public static void coracaoIndependente2(long esperaMs) {
        System.out.println("Coração independente");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        euNaoTeAcompanhoMais();
        // aqui ja nao e a versao de depuracao...
        ParaDeixaDeBater.paraDeixaDeBater(true);
        ParaDeixaDeBater.seNaoSabesOndeVais();
        // Este atraso é só para depuração. Mudar para 0 quando acabarem os testes,
        // senão fica tudo lentíssimo
        ParaDeixaDeBater.porQueTeimasEmCorrer(0);
        ParaDeixaDeBater.euNaoTeAcompanhoMais();
        ParaDeixaDeBater.seNaoSabesOndeVais2();
        ParaDeixaDeBater.paraDeixaDeBater2();
        ParaDeixaDeBater.euNaoTeAcompanhoMais2();
    }

    public static void euNaoTeAcompanhoMais() {
        System.out.println("Eu não te acompanho mais");
        // Espera de poucos milissegundos, aceitável.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
