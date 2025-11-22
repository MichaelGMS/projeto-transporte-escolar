package transporte.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBanco {

    private static final String URL_BANCO = "jdbc:postgresql://localhost:5432/transporte_escolar";
    private static final String USUARIO_BANCO = "postgres"; 
    private static final String SENHA_BANCO = "12345";

    public static Connection getConexao() {
        Connection conexao = null;
        try {
            Class.forName("org.postgresql.Driver");
            conexao = DriverManager.getConnection(URL_BANCO, USUARIO_BANCO, SENHA_BANCO);
        } catch (ClassNotFoundException e) {
            System.err.println("Erro: Driver JDBC do PostgreSQL não encontrado.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Erro ao conectar com o banco (verifique URL, usuário e senha):");
            e.printStackTrace();
        }
        return conexao;
    }
}