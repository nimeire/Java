package br.edu.exercicio4.view;
import br.edu.exercicio4.model.Pagamento;
import br.edu.exercicio4.model.PagamentoCartao;
import br.edu.exercicio4.model.PagamentoBoleto;
public class Main {

	public static void main(String[] args) {
		Pagamento pagGen = new Pagamento();
        Pagamento pagCartao = new PagamentoCartao();
        Pagamento pagBoleto = new PagamentoBoleto();

        
        System.out.println("--- Pagamentos ---");
        pagGen.processarPagamento();    
        pagCartao.processarPagamento(); 
        pagBoleto.processarPagamento();  
    

	}

}
