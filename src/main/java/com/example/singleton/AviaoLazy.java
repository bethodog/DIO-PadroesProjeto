package main.java.com.example.singleton;

public class AviaoLazy {
	
	private static AviaoLazy instancia;
	
	private AviaoLazy() {
		super();
	}
	
	public static AviaoLazy getInstancia() {
		if (instancia == null) {
			instancia = new AviaoLazy();
		}
		System.out.println("AviaoLazy getInstancia()");
		return instancia;
	}

}
