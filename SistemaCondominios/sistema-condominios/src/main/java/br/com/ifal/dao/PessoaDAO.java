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
         if (pessoa.getNum_apartamento() == null || pessoa.getCod_edificio() == null) {
             if (pessoa.getNum_apartamento() != null || pessoa.getCod_edificio() != null) {
                 throw new IllegalArgumentException("Informe o número do apartamento e o código do edifício juntos, ou deixe ambos vazios.");
             }
             stmt.setNull(2, java.sql.Types.INTEGER);
             stmt.setNull(3, java.sql.Types.INTEGER);
         } else {
             stmt.setInt(2, pessoa.getNum_apartamento());
             stmt.setInt(3, pessoa.getCod_edificio());
         }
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
        int numApartamento = rs.getInt("num_apartamento");
        Integer apartamento = rs.wasNull() ? null : numApartamento;

        int codEdificio = rs.getInt("cod_edificio");
        Integer edificio = rs.wasNull() ? null : codEdificio;

        return new Pessoa(
                rs.getString("cpf"),
                apartamento,
                edificio,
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
          if (pessoa.getNum_apartamento() == null || pessoa.getCod_edificio() == null) {
              if (pessoa.getNum_apartamento() != null || pessoa.getCod_edificio() != null) {
                  throw new IllegalArgumentException("Informe o número do apartamento e o código do edifício juntos, ou deixe ambos vazios.");
              }
              stmt.setNull(1, java.sql.Types.INTEGER);
              stmt.setNull(2, java.sql.Types.INTEGER);
          } else {
              stmt.setInt(1, pessoa.getNum_apartamento());
              stmt.setInt(2, pessoa.getCod_edificio());
          }
          stmt.setString(3, pessoa.getNome());
          stmt.setString(4, String.valueOf(pessoa.getSexo()));
          stmt.setDate(5, Date.valueOf(pessoa.getData_nascimento()));
          stmt.setString(6, pessoa.getCpf());
    }

    @Override
    protected String getColunaFullText() {
        return "nome";
    }


    public Pessoa buscarPorCpf(String cpf) throws SQLException {
        String sql = "SELECT * FROM Pessoa WHERE cpf = ?";
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, cpf);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? criarObjeto(rs) : null;
            }
        }
    }

    // DELETAR

    @Override
    protected String getColunaId() {
        return "cpf";
    }
}