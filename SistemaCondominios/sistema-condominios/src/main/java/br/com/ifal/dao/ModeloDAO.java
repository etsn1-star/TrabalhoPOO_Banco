package br.com.ifal.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import br.com.ifal.conexao.Conexao;

public abstract class ModeloDAO<T> implements AutoCloseable {

    protected Connection conexao;

    public ModeloDAO() throws SQLException {
        this.conexao = Conexao.conectar();
    }

    // Inserir
    public String inserir(T obj) throws SQLException {
        try (PreparedStatement stmt = conexao.prepareStatement(getSqlInserir())) {
            preencherParametrosInserir(stmt, obj);
            int linhas = stmt.executeUpdate();
            return linhas > 0 ? "Cadastrado com sucesso!" : "Erro ao cadastrar.";
        }
    }

    // Ler todos
    public ArrayList<T> listar() throws SQLException {
        ArrayList<T> lista = new ArrayList<>();
        String sql = String.format("SELECT * FROM %s", getNomeTabela());

        try (PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                lista.add(criarObjeto(rs));
            }
        }
        return lista;
    }

    // Buscar texto usando o índice FULLTEXT definido no SQL.
    public ArrayList<T> buscarPorTexto(String termo) throws SQLException {
        if (termo == null || termo.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe um termo para a pesquisa.");
        }

        String coluna = getColunaFullText();
        ArrayList<T> lista = new ArrayList<>();
        String sql = String.format(
                "SELECT * FROM %s WHERE MATCH(%s) AGAINST (? IN NATURAL LANGUAGE MODE)",
                getNomeTabela(), coluna);

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, termo.trim());
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(criarObjeto(rs));
                }
            }
        }
        return lista;
    }

    // Atualizar
    public String atualizar(T obj) throws SQLException {
        try (PreparedStatement stmt = conexao.prepareStatement(getSqlAtualizar())) {
            preencherParametrosAtualizar(stmt, obj);
            int linhas = stmt.executeUpdate();
            return linhas > 0 ? "Atualizado com sucesso!"
                    : "Nenhum registro encontrado para atualizar.";
        }
    }

    // Excluir por chave simples numérica
    public String excluir(int codigo) throws SQLException {
        String sql = String.format("DELETE FROM %s WHERE %s = ?", getNomeTabela(), getColunaId());
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, codigo);
            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0 ? "Registro excluído com sucesso!"
                    : "Nenhum registro encontrado com esses códigos.";
        }
    }

    // Excluir por chave composta
    public String excluir(int codigo1, int codigo2) throws SQLException {
        String sql = String.format("DELETE FROM %s WHERE %s = ? AND %s = ?",
                getNomeTabela(), getColunaId(), getSegundaColunaId());
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, codigo1);
            stmt.setInt(2, codigo2);
            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0 ? "Registro excluído com sucesso!"
                    : "Nenhum registro encontrado com esses códigos.";
        }
    }

    // Excluir por chave textual (CPF)
    public String excluir(String codigo) throws SQLException {
        String sql = String.format("DELETE FROM %s WHERE %s = ?", getNomeTabela(), getColunaId());
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, codigo);
            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0 ? "Registro excluído com sucesso!"
                    : "Nenhum registro encontrado.";
        }
    }

    // Fecha a conexão quando o DAO sai do try-with-resources.
    @Override
    public void close() throws SQLException {
        if (conexao != null && !conexao.isClosed()) {
            conexao.close();
        }
    }

    // Inserção
    protected abstract String getSqlInserir();
    protected abstract void preencherParametrosInserir(PreparedStatement stmt, T obj) throws SQLException;

    // Leitura
    protected abstract String getNomeTabela();
    protected abstract T criarObjeto(ResultSet rs) throws SQLException;

    // Por padrão, tabelas sem FULLTEXT não oferecem esta pesquisa.
    protected String getColunaFullText() {
        throw new UnsupportedOperationException("Busca Full-Text não configurada para esta tabela.");
    }

    // Atualização
    protected abstract String getSqlAtualizar();
    protected abstract void preencherParametrosAtualizar(PreparedStatement stmt, T obj) throws SQLException;

    // Exclusão
    protected abstract String getColunaId();
    protected String getSegundaColunaId() {
        return null;
    }
}
