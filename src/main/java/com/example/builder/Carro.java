package main.java.com.example.builder;

public class Carro {
    private String marca;
    private String modelo;
    private int ano;
    private String cor;
    private boolean temTetoSolar;
    private boolean temGps;

    // Construtor privado para forçar o uso do Builder
    Carro(String marca, String modelo, int ano, String cor, boolean temTetoSolar, boolean temGps) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.cor = cor;
        this.temTetoSolar = temTetoSolar;
        this.temGps = temGps;
    }

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public int getAno() {
		return ano;
	}

	public void setAno(int ano) {
		this.ano = ano;
	}

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public boolean isTemTetoSolar() {
		return temTetoSolar;
	}

	public void setTemTetoSolar(boolean temTetoSolar) {
		this.temTetoSolar = temTetoSolar;
	}

	public boolean isTemGps() {
		return temGps;
	}

	public void setTemGps(boolean temGps) {
		this.temGps = temGps;
	}

	@Override
	public String toString() {
		return "Carro [marca=" + marca + ", modelo=" + modelo + ", ano=" + ano + ", cor=" + cor + ", temTetoSolar="
				+ temTetoSolar + ", temGps=" + temGps + "]";
	}

}
