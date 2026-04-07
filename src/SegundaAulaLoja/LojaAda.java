package SegundaAulaLoja;

import SegundaAulaLoja.domain.Brinquedo;

import java.sql.SQLOutput;
import java.util.Scanner;

public class LojaAda {
    static void main() {

        Scanner sc = new Scanner(System.in);
        System.out.println("digite o nome do brinquedo: ");
        String nomeProduto = sc.nextLine();
        System.out.println("Digite a quantidade do brinquedo: ");
        int quantidadeBrinquedo = sc.nextInt();
        System.out.println("Digite o preço do brinquedo: ");
        double precoBrinquedo = sc.nextDouble();
        sc.nextLine();
        System.out.println("Digite o codigo de barras: ");
        String codigoBarras = sc.nextLine();

        Brinquedo brinquedo = new Brinquedo();
        brinquedo.setNomeBrinquedo(nomeProduto);
        brinquedo.setQuantidadeEstoque(quantidadeBrinquedo);
        brinquedo.setCodigoBarras(codigoBarras);
        brinquedo.setPrecoBrinquedo(precoBrinquedo);

        brinquedo.mostrarInformacoes();

        Brinquedo brinquedo1 = new Brinquedo(nomeProduto, quantidadeBrinquedo, precoBrinquedo, codigoBarras);
        brinquedo1.mostrarInformacoes();

        Brinquedo brinquedo2 = new Brinquedo("Boneca");
        brinquedo2.mostrarInformacoes();

    }
}
