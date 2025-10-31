package br.edu.exercio1.model;


	public class Carro extends Veiculo {
		 private int portas;

		    public Carro(String marca, String modelo, int portas) {
		        super(marca, modelo);
		        this.portas = portas;
		    }

		    public int getPortas() {
		        return portas;
		    }

		    public void setPortas(int portas) {
		        this.portas = portas;
		    }

		    @Override
		    public void mover() {
		        System.out.println("O carro " + getMarca() + " " + getModelo() + " está acelerando nas ruas!");
	    }
}
