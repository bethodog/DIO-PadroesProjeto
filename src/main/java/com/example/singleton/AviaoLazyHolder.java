package main.java.com.example.singleton;

public class AviaoLazyHolder {
	
	private static class InstanceHolder {
		public static AviaoLazyHolder instancia = new AviaoLazyHolder();
	}
	
	private AviaoLazyHolder() {
		super();
	}
	
	public static AviaoLazyHolder getInstancia() {
		System.out.println("AviaoLazyHolder getInstancia()");
		return InstanceHolder.instancia;
	}
	
}
