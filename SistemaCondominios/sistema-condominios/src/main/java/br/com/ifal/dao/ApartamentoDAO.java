package br.com.ifal.dao;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import br.com.ifal.modelo.Apartamento;
import br.com.ifal.modelo.Pessoa;

public class ApartamentoDAO extends ModeloDAO<Apartamento> {
	
	 public ApartamentoDAO() throws SQLException {
	        super();
	    }
	 
	//INSERIR

	    @Override
	    protected String getSqlInserir() {
	        return "INSERT INTO Apartamento(num_apartamento, cod_edificio, area) VALUES (?, ?, ?)";
	    }

	    @Override
	    protected void preencherParametrosInserir(PreparedStatement stmt, Apartamento apartamento) throws SQLException {
	    	
	    	 stmt.setInt(1, apartamento.getNum_apartamento());
	            stmt.setInt(2, apartamento.getCod_edificio());
	            stmt.setDouble(3, apartamento.getArea());
	    }
	    
	    //LER

	    @Override
	    protected String getNomeTabela() {
	        return "Apartamento";
	    }

	    @Override
	    protected Apartamento criarObjeto(ResultSet rs) throws SQLException {
	      return new Apartamento(
	    		  
	    		  rs.getInt("num_apartamento"),
                  rs.getInt("cod_edificio"),
                  rs.getDouble("area")
	    		  
	    		  
	        );
	      
	    }
	    
	  //ATUALIZAR

	    @Override
	    protected String getSqlAtualizar() {
	        return  "UPDATE Apartamento SET area = ? WHERE cod_edificio = ? AND num_apartamento = ?";
	    }

	    @Override
	    protected void preencherParametrosAtualizar(PreparedStatement stmt, Apartamento apartamento) throws SQLException {
	    	    stmt.setDouble(1, apartamento.getArea());
	            stmt.setInt(2, apartamento.getCod_edificio());
	            stmt.setInt(3, apartamento.getNum_apartamento());
	    }
	    
	    
	    // DELETAR

	    @Override
	    protected String getColunaId() {
	        return "cod_edificio";
	    } 
	    @Override
	    protected String getSegundaColunaId() {
			return "num_apartamento";
	    	
	    }

}
