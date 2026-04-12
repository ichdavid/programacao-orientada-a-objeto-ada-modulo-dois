package ExerciciosFixacaoCB;

public class ContaBancaria {

    private String numeroBanco;
    private String numeroAgencia;
    private String numeroConta;
    private String nomeTitular;
    private double saldo;

    ContaBancaria(String numeroAgencia, String numeroConta, String nomeTitular){
        this.numeroBanco = "007";
        this.numeroAgencia = numeroAgencia;
        this.numeroConta = numeroConta;
        this.nomeTitular = nomeTitular;
        this.saldo = 0.0;
    }

    public void sacar(double valorSac){
        if(valorSac <= saldo){
            this.saldo = saldo - valorSac;
        }
    }

    public void depositar(double deposito){
        this.saldo += deposito;
    }

    public void verSaldo(){
        System.out.println("Saldo atual: " + saldo);
    }



    public String getNumeroAgencia() {
        return numeroAgencia;
    }


    public String getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(String numeroConta) {
        this.numeroConta = numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getNomeTitular() {
        return nomeTitular;
    }

    public void setNomeTitular(String nomeTitular) {
        this.nomeTitular = nomeTitular;
    }

    @Override
    public String toString() {
        return '\n' + "Conta:" + '\n' +
                ", numeroBanco = " + numeroBanco + '\n' +
                ", numeroAgencia = " + numeroAgencia + '\n' +
                ", numeroConta = " + numeroConta + '\n' +
                ", nomeTitular = " + nomeTitular + '\n' +
                ", saldo = " + saldo;
    }
}
