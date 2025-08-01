package main.java.com.example;

import main.java.com.example.builder.Carro;
import main.java.com.example.builder.CarroBuilder;
import main.java.com.example.singleton.AviaoEager;
import main.java.com.example.singleton.AviaoLazy;
import main.java.com.example.singleton.AviaoLazyHolder;
import main.java.com.example.strategy.Barco;
import main.java.com.example.strategy.BarcoFrente;
import main.java.com.example.strategy.BarcoRe;
import main.java.com.example.strategy.Navegando;

public class MainPadroes {

	public static void main(String[] args) {
		
		System.out.println("*** Exemplo Padrao Builder ***");
        Carro carro1 = new CarroBuilder("Toyota", "Corolla", 2023).build();
        System.out.println("Carro 1: " + carro1);
        System.out.println("---");
        // Exemplo 2: Construindo um carro com cor específica e teto solar
        Carro carro2 = new CarroBuilder("Honda", "Civic", 2024).comCor("Azul").comTetoSolar().build();
        System.out.println("Carro 2: " + carro2);
        System.out.println("---");
        // Exemplo 3: Construindo um carro completo
        Carro carro3 = new CarroBuilder("Volkswagen", "Jetta", 2025).comCor("Prata").comTetoSolar().comGps().build();
        System.out.println("Carro 3: " + carro3);
        System.out.println("---");
        // Exemplo 4: Outro carro com apenas GPS
        Carro carro4 = new CarroBuilder("Ford", "Fusion", 2022).comGps().build();
        System.out.println("Carro 4: " + carro4);
        
        System.out.println(" ");
        System.out.println("##############################################################################################################################");
        System.out.println(" ");
        
        System.out.println("*** Exemplo Padrao Singleton ***");
        AviaoLazy lazy1 = AviaoLazy.getInstancia();
		System.out.println(lazy1);
        AviaoLazy lazy = AviaoLazy.getInstancia();
		System.out.println(lazy);
		lazy = AviaoLazy.getInstancia();
		System.out.println(lazy);
		System.out.println("---");
		AviaoEager eager = AviaoEager.getInstancia();
		System.out.println(eager);
		eager = AviaoEager.getInstancia();
		System.out.println(eager);
		System.out.println("---");
		AviaoLazyHolder lazyHolder = AviaoLazyHolder.getInstancia();
		System.out.println(lazyHolder);
		lazyHolder = AviaoLazyHolder.getInstancia();
		System.out.println(lazyHolder);
		
		System.out.println(" ");
        System.out.println("##############################################################################################################################");
        System.out.println(" ");
        
        System.out.println("*** Exemplo Padrao Strategy ***");
        Barco frente = new BarcoFrente();
		Barco re = new BarcoRe();
		Navegando nav = new Navegando();
		nav.setDirecao(frente);
		nav.mover();
		nav.mover();
		System.out.println("---");
		nav.setDirecao(re);
		nav.mover();
		System.out.println("---");
		nav.setDirecao(frente);
		nav.mover();
		nav.mover();

		System.out.println(" ");
        System.out.println("##############################################################################################################################");
        System.out.println(" ");
	}

}
