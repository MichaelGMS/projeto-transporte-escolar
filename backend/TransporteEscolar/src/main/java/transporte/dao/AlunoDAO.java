package transporte.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import transporte.entidades.Aluno;

public class AlunoDAO {

    public boolean cadastrarAluno(Aluno aluno) {
        String sql = "INSERT INTO aluno (nome_aluno, endereco_aluno, destino_colegio, motorista_id, responsavel_id, presenca_confirmada) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conexao = ConexaoBanco.getConexao();
             PreparedStatement declaracao = conexao.prepareStatement(sql)) {
            declaracao.setString(1, aluno.getNomeAluno());
            declaracao.setString(2, aluno.getEnderecoAluno());
            declaracao.setString(3, aluno.getDestinoColegio());
            declaracao.setLong(4, aluno.getMotoristaId());
            declaracao.setLong(5, aluno.getResponsavelId());
            declaracao.setBoolean(6, false);
            declaracao.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar aluno: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public boolean editarAluno(Aluno aluno) {
        String sql = "UPDATE aluno SET nome_aluno = ?, endereco_aluno = ?, destino_colegio = ?, responsavel_id = ? WHERE id = ?";
        try (Connection conexao = ConexaoBanco.getConexao();
             PreparedStatement declaracao = conexao.prepareStatement(sql)) {
            declaracao.setString(1, aluno.getNomeAluno());
            declaracao.setString(2, aluno.getEnderecoAluno());
            declaracao.setString(3, aluno.getDestinoColegio());
            declaracao.setLong(4, aluno.getResponsavelId());
            declaracao.setLong(5, aluno.getId());
            declaracao.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Erro ao editar aluno: " + e.getMessage());
            return false;
        }
    }

    public boolean deletarAluno(long id) {
        String sql = "DELETE FROM aluno WHERE id = ?";
        try (Connection conexao = ConexaoBanco.getConexao();
             PreparedStatement declaracao = conexao.prepareStatement(sql)) {
            declaracao.setLong(1, id);
            declaracao.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Erro ao deletar aluno: " + e.getMessage());
            return false;
        }
    }

    public List<Aluno> listarAlunosPorMotorista(long motoristaId) {
        List<Aluno> alunos = new ArrayList<>();
        String sql = "SELECT * FROM aluno WHERE motorista_id = ?";
        try (Connection conexao = ConexaoBanco.getConexao();
             PreparedStatement declaracao = conexao.prepareStatement(sql)) {
            declaracao.setLong(1, motoristaId);
            try (ResultSet resultado = declaracao.executeQuery()) {
                while (resultado.next()) {
                    alunos.add(extrairAluno(resultado));
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar alunos por motorista: " + e.getMessage());
        }
        return alunos;
    }
    
    public List<Aluno> listarAlunosPorResponsavel(long responsavelId) {
        List<Aluno> alunos = new ArrayList<>();
        String sql = "SELECT * FROM aluno WHERE responsavel_id = ?";
        try (Connection conexao = ConexaoBanco.getConexao();
             PreparedStatement declaracao = conexao.prepareStatement(sql)) {
            declaracao.setLong(1, responsavelId);
            try (ResultSet resultado = declaracao.executeQuery()) {
                while (resultado.next()) {
                    alunos.add(extrairAluno(resultado));
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar alunos por responsavel: " + e.getMessage());
        }
        return alunos;
    }
    
    public boolean atualizarPresenca(long alunoId, boolean status) {
        String sql = "UPDATE aluno SET presenca_confirmada = ? WHERE id = ?";
        try (Connection conexao = ConexaoBanco.getConexao();
             PreparedStatement declaracao = conexao.prepareStatement(sql)) {
            declaracao.setBoolean(1, status);
            declaracao.setLong(2, alunoId);
            declaracao.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar presença: " + e.getMessage());
            return false;
        }
    }
    
    private Aluno extrairAluno(ResultSet resultado) throws SQLException {
        Aluno aluno = new Aluno();
        aluno.setId(resultado.getLong("id"));
        aluno.setNomeAluno(resultado.getString("nome_aluno"));
        aluno.setEnderecoAluno(resultado.getString("endereco_aluno"));
        aluno.setDestinoColegio(resultado.getString("destino_colegio"));
        aluno.setPresencaConfirmada(resultado.getBoolean("presenca_confirmada"));
        aluno.setMotoristaId(resultado.getLong("motorista_id"));
        aluno.setResponsavelId(resultado.getLong("responsavel_id"));
        return aluno;
    }
    
    public List<Aluno> listarAlunosConfirmados(long motoristaId) {
        List<Aluno> alunos = new ArrayList<>();
        String sql = "SELECT * FROM aluno WHERE motorista_id = ? AND presenca_confirmada = true";
        
        try (Connection conexao = ConexaoBanco.getConexao();
             PreparedStatement declaracao = conexao.prepareStatement(sql)) {
            
            declaracao.setLong(1, motoristaId);
            
            try (ResultSet resultado = declaracao.executeQuery()) {
                while (resultado.next()) {
                    alunos.add(extrairAluno(resultado)); 
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao listar alunos confirmados: " + e.getMessage());
        }
        return alunos;
    }
}