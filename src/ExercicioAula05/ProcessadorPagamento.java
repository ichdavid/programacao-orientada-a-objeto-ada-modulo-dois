package ExercicioAula05;

import java.util.List;

public class ProcessadorPagamento {
    // colocar a palavra static
    public static void processarPagamentos(List<Pagamento> pagamentos) {

        for (Pagamento pagamento: pagamentos) {
            pagamento.fazerPagamento();
            System.out.println();
        }
    }
}
