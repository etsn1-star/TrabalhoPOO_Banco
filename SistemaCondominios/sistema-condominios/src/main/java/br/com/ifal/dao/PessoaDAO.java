package br.com.ifal.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;

import br.com.ifal.modelo.Pessoa;

public class PessoaDAO extends ModeloDAO<Pessoa> {

    public PessoaDAO() throws SQLException {
        super();
    }

    //INSERIR

    @Override
    protected String getSqlInserir() {
        return "INSERT INTO Pessoa(cpf, num_apartamento, cod_edificio, nome, sexo, data_nascimento) VALUES (?, ?, ?, ?, ?, ?)";
    }

    @Override
    protected void preencherParametrosInserir(PreparedStatement stmt, Pessoa pessoa) throws SQLException {
    	
    	 stmt.setString(1, pessoa.getCpf());
         stmt.setInt(2, pessoa.getNum_apartamento());
         stmt.setInt(3, pessoa.getCod_edificio());
         stmt.setString(4, pessoa.getNome());
         stmt.setString(5, String.valueOf(pessoa.getSexo()));
         stmt.setDate(6, Date.valueOf(pessoa.getData_nascimento()));
    }

    //LER

    @Override
    protected String getNomeTabela() {
        return "Pessoa";
    }

    @Override
    protected Pessoa criarObjeto(ResultSet rs) throws SQLException {
        return new Pessoa(
        		 rs.getString("cpf"),
                 rs.getInt("num_apartamento"),
                 rs.getInt("cod_edificio"),
                 rs.getString("nome"),
                 rs.getString("sexo").charAt(0),
                 rs.getDate("data_nascimento").toLocalDate()
        );
    }

    //ATUALIZAR

    @Override
    protected String getSqlAtualizar() {
        return "UPDATE Pessoa SET num_apartamento = ?, cod_edificio = ?, nome = ?, sexo = ?, data_nascimento = ? WHERE cpf = ?";
    }

    @Override
    protected void preencherParametrosAtualizar(PreparedStatement stmt, Pessoa pessoa) throws SQLException {
    	  stmt.setInt(1, pessoa.getNum_apartamento());
          stmt.setInt(2, pessoa.getCod_edificio());
          stmt.setString(3, pessoa.getNome());
          stmt.setString(4, String.valueOf(pessoa.getSexo()));
          stmt.setDate(5, Date.valueOf(pessoa.getData_nascimento()));
          stmt.setString(6, pessoa.getCpf());
    }

    // DELETAR

    @Override
    protected String getColunaId() {
        return "cpf";
    }
}