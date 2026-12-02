package br.com.ifal.modelo;

public class Apartamento {
	
	private int num_apartamento;
	private int cod_edificio;
	private double area;

	public Apartamento(int num_apartamento, int cod_edificio, double area) {
		this.setNum_apartamento(num_apartamento);
		this.setCod_edificio(cod_edificio);
		this.setArea(area);
	}

	public int getNum_apartamento() {
		return num_apartamento;
	}

	public void setNum_apartamento(int num_apartamento) {
		this.num_apartamento = num_apartamento;
	}

	public int getCod_edificio() {
		return cod_edificio;
	}

	public void setCod_edificio(int cod_edificio) {
		this.cod_edificio = cod_edificio;
	}

	public double getArea() {
		return area;
	}

	public void setArea(double area) {
		this.area = area;
	}


}
