package br.edu.exercicio5.view;
import br.edu.exercicio5.model.Conversor;
public class Main {

	public static void main(String[] args) {
		
		Conversor conv = new Conversor();

        
        double f = conv.converter(25.0);      
        double milhas = conv.converter(10);    
        String maiuscula = conv.converter("Você está vendo agora na sua"
        		+ " tela a conversão de medidas");

        System.out.println("--- Conversões ---");
        System.out.println("25°C em Fahrenheit: " + f);
        System.out.println("10 km em milhas: " + milhas);
        System.out.println("Texto em maiúsculas: " + maiuscula);
    
	}

}
