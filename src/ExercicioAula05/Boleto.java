package ExercicioAula05;

public class Boleto implements Pagamento{
    private String codigo;

    public Boleto(String codigo) {
        this.codigo = codigo;
    }

    public String getCodigo() {
        return codigo;
    }

    @Override
    public void fazerPagamento() {
        System.out.println("Pagando boleto: " + codigo);
    }
}

