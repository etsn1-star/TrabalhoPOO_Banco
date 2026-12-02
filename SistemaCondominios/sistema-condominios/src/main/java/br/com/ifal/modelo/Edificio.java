package br.com.ifal.modelo;

import java.time.LocalDate;

public class Edificio {

	private int cod_edificio;
	private String endereco;
	private LocalDate data_construcao;
	private LocalDate data_vistoria;

	//construtores
	public Edificio(String endereco, LocalDate data_construcao, LocalDate data_vistoria) {
		this.endereco = endereco;
		this.data_construcao = data_construcao;
		this.data_vistoria = data_vistoria;
	}
	public Edificio(int cod_edificio, String endereco, LocalDate data_construcao, LocalDate data_vistoria) {
		this.cod_edificio = cod_edificio;
		this.endereco = endereco;
		this.data_construcao = data_construcao;
		this.data_vistoria = data_vistoria;
	}

	//getters e setters
	public int getCod_edificio() {
		return cod_edificio;
	}
	public void setCod_edificio(int cod_edificio) {
		this.cod_edificio = cod_edificio;
	}
	public String getEndereco() {
		return endereco;
	}
	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}
	public LocalDate getData_construcao() {
		return data_construcao;
	}
	public void setData_construcao(LocalDate data_construcao) {
		this.data_construcao = data_construcao;
	}
	public LocalDate getData_vistoria() {
		return data_vistoria;
	}
	public void setData_vistoria(LocalDate data_vistoria) {
		this.data_vistoria = data_vistoria;
	}



	
}
