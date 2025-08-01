package main.java.com.example.builder;

public class CarroBuilder {
	
	public String marca;
	public String modelo;
	public int ano;
	public String cor = "Preto"; // Valor padrão
	public boolean temTetoSolar = false; // Valor padrão
	public boolean temGps = false; // Valor padrão
	
	public CarroBuilder(String marca, String modelo, int ano) {
	    this.marca = marca;
	    this.modelo = modelo;
	    this.ano = ano;
	}
	
	public CarroBuilder comCor(String cor) {
	    this.cor = cor;
	    return this;
	}
	
	public CarroBuilder comTetoSolar() {
	    this.temTetoSolar = true;
	    return this;
	}
	
	public CarroBuilder comGps() {
	    this.temGps = true;
	    return this;
	}
	
	public Carro build() {
	    return new Carro(marca, modelo, ano, cor, temTetoSolar, temGps);
	}

}
