package br.com.ifal.modelo;

import java.time.LocalDate;

public class Pessoa {

	    private String cpf;
	    private int num_apartamento;
	    private int cod_edificio;
	    private String nome;
	    private char sexo;
	    private LocalDate data_nascimento;

	    public Pessoa(String cpf, int num_apartamento, int cod_edificio,
	                  String nome, char sexo, LocalDate data_nascimento) {
	        this.cpf = cpf;
	        this.num_apartamento = num_apartamento;
	        this.cod_edificio = cod_edificio;
	        this.nome = nome;
	        this.sexo = sexo;
	        this.data_nascimento = data_nascimento;
	    }

	    public String getCpf() {
	        return cpf;
	    }

	    public void setCpf(String cpf) {
	        this.cpf = cpf;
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

	    public String getNome() {
	        return nome;
	    }

	    public void setNome(String nome) {
	        this.nome = nome;
	    }

	    public char getSexo() {
	        return sexo;
	    }

	    public void setSexo(char sexo) {
	        this.sexo = sexo;
	    }

	    public LocalDate getData_nascimento() {
	        return data_nascimento;
	    }

	    public void setData_nascimento(LocalDate data_nascimento) {
	        this.data_nascimento = data_nascimento;
	    }
	}
	
	

