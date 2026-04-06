package SegundaAulaHeranca;

public class TesteHeranca {
    static void main() {

        /*Cachorro cachorro = new Cachorro();
        cachorro.setNome("Bob");
        cachorro.setRaca("vira-lata");
        System.out.println(cachorro);

        Papagaio papagaio = new Papagaio();
        papagaio.setNome("Maria");
        System.out.println(papagaio);*/

        Papagaio papagaio = new Papagaio();
        papagaio.emitirSom();
        papagaio.comer();

    }
}
