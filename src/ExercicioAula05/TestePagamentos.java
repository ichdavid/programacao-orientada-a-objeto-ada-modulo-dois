package ExercicioAula05;

import java.util.ArrayList;
import java.util.List;

public class TestePagamentos {
    static void main() {
        List<Pagamento> pagamentos = new ArrayList<>();

        pagamentos.add(new CartaoCredito("0000-1111-2222-3333"));
        pagamentos.add(new Boleto("012234567899874561230"));
        pagamentos.add(new Pix("testejava@gmail.com"));

        ProcessadorPagamento.processarPagamentos(pagamentos);


    }
}
