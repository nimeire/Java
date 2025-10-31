package br.edu.exercio1.view;

import br.edu.exercio1.model.Veiculo;
import br.edu.exercio1.model.Bicicleta;
import br.edu.exercio1.model.Carro;

public class Main {
    public static void main(String[] args) {

      
        Carro carro = new Carro("Toyota", "Corolla", 4);
        Bicicleta bike = new Bicicleta("Caloi", "Elite", true);

       
        System.out.println("=== Informações dos Veículos ===");
        System.out.println("Carro: " + carro.getMarca() + " " + carro.getModelo() + " (" + carro.getPortas() + " portas)");
        System.out.println("Bicicleta: " + bike.getMarca() + " " + bike.getModelo() + " - Tem marcha? " + bike.isTemMarcha());

        System.out.println("\n=== Movimentação ===");

       
        Veiculo v1 = carro;
        Veiculo v2 = bike;

        v1.mover();
        v2.mover();

        carro.setModelo("Yaris");
        bike.setTemMarcha(false);

        System.out.println("\n=== Após alterações ===");
        System.out.println("Novo modelo do carro: " + carro.getModelo());
        System.out.println("Bicicleta tem marcha? " + bike.isTemMarcha());
    }
}