package ExerciciosFixacaoCB;

public class ContaPoupanca extends ContaBancaria{

    ContaPoupanca(String numeroAgencia, String numeroConta, String nomeTitular) {
        super(numeroAgencia, numeroConta, nomeTitular);
    }
    //Método calcularNovoSaldo, que recebe a taxa de rendimento da poupança e atualiza o saldo.

    public void calcularNovoSaldo (double taxaRendimento){

        double novoSaldo = getSaldo() * taxaRendimento;

        depositar(novoSaldo);

        System.out.println("Seu novo saldo é: " + getSaldo());
    }
}
