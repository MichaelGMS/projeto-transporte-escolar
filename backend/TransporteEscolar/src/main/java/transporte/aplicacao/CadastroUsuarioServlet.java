package transporte.aplicacao;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.google.gson.Gson;
import transporte.dao.MotoristaDAO;
import transporte.dao.ResponsavelDAO;
import transporte.entidades.Motorista;
import transporte.entidades.Responsavel;

@WebServlet("/cadastro")
public class CadastroUsuarioServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private MotoristaDAO motoristaDAO = new MotoristaDAO();
    private ResponsavelDAO responsavelDAO = new ResponsavelDAO();
    private Gson gson = new Gson();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        try {
            StringBuilder buffer = new StringBuilder();
            String linha;
            while ((linha = request.getReader().readLine()) != null) {
                buffer.append(linha);
            }
            String dadosJson = buffer.toString();
            
            CadastroRequest cadastroReq = gson.fromJson(dadosJson, CadastroRequest.class);
            String email = cadastroReq.email;
            
            if (motoristaDAO.buscarPorEmail(email) || responsavelDAO.buscarPorEmail(email)) {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                response.getWriter().write("{\"mensagem\": \"Erro: Este e-mail já está em uso.\"}");
                return;
            }

            boolean sucesso = false;
            
            if ("MOTORISTA".equals(cadastroReq.tipoUsuario)) {
                Motorista motorista = new Motorista();
                motorista.setNome(cadastroReq.nome);
                motorista.setEmail(cadastroReq.email);
                motorista.setSenha(cadastroReq.senha);
                sucesso = motoristaDAO.cadastrarMotorista(motorista);
                
            } else if ("RESPONSAVEL".equals(cadastroReq.tipoUsuario)) {
                Responsavel responsavel = new Responsavel();
                responsavel.setNome(cadastroReq.nome);
                responsavel.setEmail(cadastroReq.email);
                responsavel.setSenha(cadastroReq.senha);
                sucesso = responsavelDAO.cadastrarResponsavel(responsavel);
            }

            if (sucesso) {
                response.setStatus(HttpServletResponse.SC_CREATED);
                response.getWriter().write("{\"mensagem\": \"Usuário cadastrado com sucesso!\"}");
            } else {
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                response.getWriter().write("{\"mensagem\": \"Erro ao cadastrar usuário no banco.\"}");
            }
            
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"mensagem\": \"Erro interno no servidor: " + e.getMessage() + "\"}");
            e.printStackTrace();
        }
    }
    
    private static class CadastroRequest {
        String nome;
        String email;
        String senha;
        String tipoUsuario;
    }
}