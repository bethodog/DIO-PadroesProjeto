package main.java.com.example.singleton;

public class AviaoEager {
	
	private static AviaoEager instancia = new AviaoEager();
	
	private AviaoEager() {
		super();
	}
	
	public static AviaoEager getInstancia() {
		System.out.println("AviaoEager getInstancia()");
		return instancia;
	}

}
