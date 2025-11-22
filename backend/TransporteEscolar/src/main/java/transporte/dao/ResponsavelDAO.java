package transporte.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import transporte.entidades.Responsavel;

public class ResponsavelDAO {

    public boolean cadastrarResponsavel(Responsavel responsavel) {
        String sql = "INSERT INTO responsavel (nome, email, senha) VALUES (?, ?, ?)";
        try (Connection conexao = ConexaoBanco.getConexao();
             PreparedStatement declaracao = conexao.prepareStatement(sql)) {
            declaracao.setString(1, responsavel.getNome());
            declaracao.setString(2, responsavel.getEmail());
            declaracao.setString(3, responsavel.getSenha()); 
            declaracao.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar responsável: " + e.getMessage());
            return false;
        }
    }

    public boolean buscarPorEmail(String email) {
        String sql = "SELECT 1 FROM responsavel WHERE email = ?";
        try (Connection conexao = ConexaoBanco.getConexao();
             PreparedStatement declaracao = conexao.prepareStatement(sql)) {
            declaracao.setString(1, email);
            try (ResultSet resultado = declaracao.executeQuery()) {
                return resultado.next();
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar responsável por email: " + e.getMessage());
            return false;
        }
    }

    public Responsavel buscarPorEmailESenha(String email, String senha) {
        String sql = "SELECT * FROM responsavel WHERE email = ? AND senha = ?";
        try (Connection conexao = ConexaoBanco.getConexao();
             PreparedStatement declaracao = conexao.prepareStatement(sql)) {
            declaracao.setString(1, email);
            declaracao.setString(2, senha);
            try (ResultSet resultado = declaracao.executeQuery()) {
                if (resultado.next()) {
                    Responsavel responsavel = new Responsavel();
                    responsavel.setId(resultado.getLong("id"));
                    responsavel.setNome(resultado.getString("nome"));
                    responsavel.setEmail(resultado.getString("email"));
                    return responsavel;
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar responsável por login: " + e.getMessage());
        }
        return null;
    }
    
    public List<Responsavel> buscarTodosResponsaveis() {
        List<Responsavel> responsaveis = new ArrayList<>();
        String sql = "SELECT id, nome, email FROM responsavel ORDER BY nome ASC"; 
        try (Connection conexao = ConexaoBanco.getConexao();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Responsavel r = new Responsavel();
                r.setId(rs.getLong("id"));
                r.setNome(rs.getString("nome"));
                r.setEmail(rs.getString("email"));
                responsaveis.add(r);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar todos os responsáveis: " + e.getMessage());
        }
        return responsaveis;
    }
}