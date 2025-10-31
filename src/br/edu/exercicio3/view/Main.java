package br.edu.exercicio3.view;
import br.edu.exercicio3.model.Produto;
public class Main {

	public static void main(String[] args) {
		
		Produto p1 = new Produto("Caneta");
        Produto p2 = new Produto("Caderno", 15.50);
        Produto p3 = new Produto("Mochila", 120.0, 10);

       
        System.out.println("--- Produtos ---");
        p1.mostrarInfo();
        p2.mostrarInfo();
        p3.mostrarInfo();
	}

}
