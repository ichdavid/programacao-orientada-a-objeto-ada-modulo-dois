package ExerciciosFixacaoCB;

public class TestePrincipal {
    static void main() {
        /*ContaBancaria conta1 = new ContaBancaria("000-1", "00000000001", "david bruno");
        //System.out.println(conta1.depositar(100.0));
        //.out.println(conta1.depositar(200.0));

        conta1.verSaldo();
        conta1.depositar(100.0);
        conta1.verSaldo();
        conta1.sacar(50);
        conta1.verSaldo();*/


        ContaPoupanca conta2 = new ContaPoupanca("000-2", "00000000002", "Alexandre");
        conta2.depositar(100);
        conta2.verSaldo();
        conta2.calcularNovoSaldo(0.005);

    }
}
