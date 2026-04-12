package ExercicioAula05;

public class Pix implements Pagamento{

    private String chavePix;

    public Pix(String chavePix){
        this.chavePix = chavePix;
    }

    public String getChavePix() {
        return chavePix;
    }

    @Override
    public void fazerPagamento() {
        System.out.println("Pagando com pix: " + chavePix);
    }
}
