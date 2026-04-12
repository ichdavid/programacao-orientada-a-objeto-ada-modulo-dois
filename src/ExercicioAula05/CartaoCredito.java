package ExercicioAula05;

public class CartaoCredito implements Pagamento {
    private String numero;

    public CartaoCredito(String numero) {
        this.numero = numero;
    }

    public String getNumero() {
        return numero;
    }

    @Override
    public void fazerPagamento() {
        System.out.println("Pagando com cartão: " + numero);
    }
}