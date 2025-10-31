package br.edu.exercio1.model;

public class Bicicleta extends Veiculo {
	private boolean temMarcha;

    public Bicicleta(String marca, String modelo, boolean temMarcha) {
        super(marca, modelo);
        this.temMarcha = temMarcha;
    }

    public boolean isTemMarcha() {
        return temMarcha;
    }

    public void setTemMarcha(boolean temMarcha) {
        this.temMarcha = temMarcha;
    }

    @Override
    public void mover() {
        System.out.println("A bicicleta " + getMarca() + " " + getModelo() + " está pedalando pela ciclovia!");
    }
}
