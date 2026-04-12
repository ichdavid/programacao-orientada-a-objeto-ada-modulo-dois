package ExerciciosFixacaoCB;

public class ContaEspecial extends ContaBancaria {
    private double LimiteCE;


    ContaEspecial(String numeroAgencia, String numeroConta, String nomeTitular) {
        super(numeroAgencia, numeroConta, nomeTitular);
    }

    public double getLimiteCE() {
        return LimiteCE;
    }

    public void setLimiteCE(double limiteCE) {
        LimiteCE = limiteCE;
    }

    @Override
    public String toString() {
        return "ContaEspecial{" +
                "LimiteCE=" + LimiteCE +
                '}';
    }

}
