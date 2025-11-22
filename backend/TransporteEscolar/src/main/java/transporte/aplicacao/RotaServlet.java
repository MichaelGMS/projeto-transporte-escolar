// NOVO FICHEIRO: transporte.aplicacao.RotaServlet.java

package transporte.aplicacao;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.google.gson.Gson;
import transporte.dao.AlunoDAO;
import transporte.entidades.Aluno;

@WebServlet("/rota/confirmados")
public class RotaServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private AlunoDAO alunoDAO = new AlunoDAO();
    private Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        HttpSession sessao = request.getSession(false);

        String tipoUsuarioNome = sessao != null ? (String) sessao.getAttribute("tipoUsuarioNome") : null;
        if (!"MOTORISTA".equals(tipoUsuarioNome)) { 
            response.setStatus(HttpServletResponse.SC_FORBIDDEN); 
            response.getWriter().write("{\"mensagem\": \"Acesso negado.\"}");
            return;
        }
        
        Long motoristaId = (Long) sessao.getAttribute("usuarioId");
        
        try {
            List<Aluno> alunosConfirmados = alunoDAO.listarAlunosConfirmados(motoristaId);
            
            String jsonResposta = gson.toJson(alunosConfirmados);
            response.setStatus(HttpServletResponse.SC_OK);
            response.getWriter().write(jsonResposta);
            
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"mensagem\": \"Erro ao buscar alunos confirmados: " + e.getMessage() + "\"}");
            e.printStackTrace();
        }
    }
}