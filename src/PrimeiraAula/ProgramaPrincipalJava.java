package PrimeiraAula;

public class ProgramaPrincipalJava {
    static void main() {

        Filme carros = new Filme();
        /*carros.nome = "carros";
        carros.duracao = 60;
        carros.nota = 5;
        carros.diretor = "thiago";
        carros.genero = "infantil";

        System.out.println(carros.nome);*/

        Filme orgulhoEpreconceito = new Filme();
        /*orgulhoEpreconceito.nome = "Orgulho e Preconceito";
        orgulhoEpreconceito.duracao = 120;
        orgulhoEpreconceito.nota = 5;
        orgulhoEpreconceito.genero = "romance";
        orgulhoEpreconceito.diretor = "thiago malhães";*/

        orgulhoEpreconceito.setNome("Orgulho e preconceito");
        System.out.println(orgulhoEpreconceito.getNome());
        orgulhoEpreconceito.setDiretor("thiago malhães");
        orgulhoEpreconceito.setNota(5);
        orgulhoEpreconceito.setDuracao(120);
        orgulhoEpreconceito.setGenero("Romance");
        System.out.println(orgulhoEpreconceito);

        Filme hP = new Filme("Harry potter");
        System.out.println(hP);
    }

}
