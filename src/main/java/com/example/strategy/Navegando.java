package main.java.com.example.strategy;

public class Navegando {
	
	private Barco barco;
	
	public void setDirecao(Barco barco) {
		System.out.println("... mudando a direcao ...");
		this.barco = barco;
	}
	
	public void mover() {
		System.out.println("Se movendo");
		this.barco.mover();
	}

}
