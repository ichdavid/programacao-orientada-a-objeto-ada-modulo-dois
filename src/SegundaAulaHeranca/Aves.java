package SegundaAulaHeranca;

public class Aves extends Animal{
    public void voar(){
        System.out.println("Animal voando");
    }


    @Override
    public void comer() {
        System.out.println("A ave esta comendo");
    }

    @Override
    public void emitirSom() {

    }
}
