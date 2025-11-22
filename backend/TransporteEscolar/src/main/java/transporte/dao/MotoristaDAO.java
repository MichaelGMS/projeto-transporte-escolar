package transporte.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import transporte.entidades.Motorista;

public class MotoristaDAO {

    public boolean cadastrarMotorista(Motorista motorista) {
        String sql = "INSERT INTO motorista (nome, email, senha) VALUES (?, ?, ?)";
        try (Connection conexao = ConexaoBanco.getConexao();
             PreparedStatement declaracao = conexao.prepareStatement(sql)) {
            declaracao.setString(1, motorista.getNome());
            declaracao.setString(2, motorista.getEmail());
            declaracao.setString(3, motorista.getSenha()); 
            declaracao.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar motorista: " + e.getMessage());
            return false;
        }
    }

    public boolean buscarPorEmail(String email) {
        String sql = "SELECT 1 FROM motorista WHERE email = ?";
        try (Connection conexao = ConexaoBanco.getConexao();
             PreparedStatement declaracao = conexao.prepareStatement(sql)) {
            declaracao.setString(1, email);
            try (ResultSet resultado = declaracao.executeQuery()) {
                return resultado.next();
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar motorista por email: " + e.getMessage());
            return false;
        }
    }

    public Motorista buscarPorEmailESenha(String email, String senha) {
        String sql = "SELECT * FROM motorista WHERE email = ? AND senha = ?";
        try (Connection conexao = ConexaoBanco.getConexao();
             PreparedStatement declaracao = conexao.prepareStatement(sql)) {
            declaracao.setString(1, email);
            declaracao.setString(2, senha);
            try (ResultSet resultado = declaracao.executeQuery()) {
                if (resultado.next()) {
                    Motorista motorista = new Motorista();
                    motorista.setId(resultado.getLong("id"));
                    motorista.setNome(resultado.getString("nome"));
                    motorista.setEmail(resultado.getString("email"));
                    return motorista;
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar motorista por login: " + e.getMessage());
        }
        return null;
    }
}