package br.com.ifal.dao;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import br.com.ifal.modelo.Edificio;

public class EdificioDAO extends ModeloDAO<Edificio>{
	
	public EdificioDAO () throws SQLException {
		super();
	}

	  //INSERIR

    @Override
    protected String getSqlInserir() {
    	//o codigo é auto increment
        return "INSERT INTO Edificio(endereco, data_construcao, data_vistoria) VALUES (?, ?, ?)";
    }

   
    	
    @Override
    protected void preencherParametrosInserir(PreparedStatement stmt, Edificio edificio) throws SQLException {
    	
    	stmt.setString(1, edificio.getEndereco());
    	stmt.setDate(2, Date.valueOf(edificio.getData_construcao()));
    		stmt.setDate(3, Date.valueOf(edificio.getData_vistoria()));
    }
    
    
    //Ler
    @Override
    protected String getNomeTabela() {
        return "Edificio";
    }

    @Override
    protected Edificio criarObjeto(ResultSet rs) throws SQLException {
        return new Edificio(
        		   rs.getInt("cod_edificio"),
	                rs.getString("endereco"),
	                rs.getDate("data_construcao").toLocalDate(),
	                rs.getDate("data_vistoria").toLocalDate()
        		
        		
        );
    }
    //Atualizar
    
    @Override
    protected String getSqlAtualizar() {
        return "UPDATE Edificio SET endereco = ?, data_construcao = ?, data_vistoria = ? WHERE cod_edificio = ?";
    }

    @Override
    protected void preencherParametrosAtualizar(PreparedStatement stmt, Edificio edificio) throws SQLException {
    	  stmt.setString(1, edificio.getEndereco());
	        stmt.setDate(2, Date.valueOf(edificio.getData_construcao()));
	        stmt.setDate(3, Date.valueOf(edificio.getData_vistoria()));
	        stmt.setInt(4, edificio.getCod_edificio());
    }
    
    @Override
    protected String getColunaFullText() {
        return "endereco";
    }

    //Deletar
    @Override
    protected String getColunaId() {
        return "cod_edificio";
    }
    
}
