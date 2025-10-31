package br.edu.exercicio2.view;
import br.edu.exercicio2.model.Calculadora;
public class Main {

	public static void main(String[] args) {
		
		 Calculadora calc = new Calculadora("Minha Calculadora");

	       
	        System.out.println("--- Teste da Calculadora ---");
	        System.out.println("Soma de 2 + 3 = " + calc.somar(2, 3));
	        System.out.println("Soma de 1 + 4 + 5 = " + calc.somar(1, 4, 5));
	        System.out.println("Soma de 2.5 + 3.7 = " + calc.somar(2.5, 3.7));
	    }
	}


