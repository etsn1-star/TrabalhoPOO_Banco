package br.com.ifal.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import br.com.ifal.conexao.Conexao;

public abstract class ModeloDAO<T> {

	protected Connection conexao;
	
	public ModeloDAO() throws SQLException {
	
		this.conexao = Conexao.conectar();
		
		}
  
	//Inserir
	  public String inserir(T obj) throws SQLException {
	        try (PreparedStatement stmt = conexao.prepareStatement(getSqlInserir())) {
	            preencherParametrosInserir(stmt, obj);
	            int linhas = stmt.executeUpdate();
	            return linhas > 0 ? "Cadastrado com sucesso!" : "Erro ao cadastrar.";
	        }
	    }
    
    
	  //Ler
    public ArrayList<T> listar() throws SQLException{
    	 ArrayList<T> lista = new ArrayList<>();
    	 String sql = "SELECT * FROM %s".formatted(getNomeTabela());
    	
    	  try (PreparedStatement stmt = conexao.prepareStatement(sql);
    	             ResultSet rs = stmt.executeQuery()) {
    		  
    		  while (rs.next()) {
                  lista.add(criarObjeto(rs));
              }
    }
    	  
    	  return lista;
    	  
    }
    
    //Atualizar
    public String atualizar(T obj) throws SQLException {
    	
    	try(PreparedStatement stmt = conexao.prepareStatement(getSqlAtualizar())){
    		preencherParametrosAtualizar(stmt, obj);
    		  int linhas = stmt.executeUpdate();
              return linhas > 0 ? "Atualizado com sucesso!" : "Nenhum registro encontrado para atualizar.";
    	}
    	
    	
    	
    }
    
    //Excluir
    public String excluir(int codigo) throws SQLException {
        String sql = "DELETE FROM %s WHERE %s = ?".formatted(getNomeTabela(), getColunaId());

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, codigo);
            int linhasAfetadas = stmt.executeUpdate();
         
            return linhasAfetadas > 0 ? "Registro excluído com sucesso!"  : "Nenhum registro encontrado com esses códigos.";
        	   
           }
        
    }
    
  //Uma sobrecarga pra resolver a chave composta
    
    public String excluir(int codigo1, int codigo2) throws SQLException {
        String sql = "DELETE FROM %s WHERE %s = ? AND %s = ?".formatted(getNomeTabela(), getColunaId(), getSegundaColunaId());

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, codigo1);
            stmt.setInt(2, codigo2);
            int linhasAfetadas = stmt.executeUpdate();
         
            return linhasAfetadas > 0 ? "Registro excluído com sucesso!"  : "Nenhum registro encontrado com esses códigos.";
        	   
           }
        
    }
    
    //Sobrecarga para resolver discrepancia de tipos
    public String excluir(String codigo) throws SQLException {
        String sql = "DELETE FROM %s WHERE %s = ?".formatted(getNomeTabela(), getColunaId());

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, codigo);
            int linhasAfetadas = stmt.executeUpdate();

            return linhasAfetadas > 0
                ? "Registro excluído com sucesso!"
                : "Nenhum registro encontrado.";
        }
    }
    
   
   
    
    //Inserção
    protected abstract String getSqlInserir();
    protected abstract void preencherParametrosInserir(PreparedStatement stmt, T obj) throws SQLException;
    
    //Leitura
    protected abstract String getNomeTabela();
    protected abstract T criarObjeto(ResultSet rs) throws SQLException;
    
    //Atualização
    protected abstract String getSqlAtualizar();
    protected abstract void preencherParametrosAtualizar(PreparedStatement stmt, T obj) throws SQLException;
    
    //Exclusão
    protected abstract String getColunaId();
    protected String getSegundaColunaId() {
        return null;
    }
    
}
