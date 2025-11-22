package transporte.aplicacao;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import com.google.gson.Gson;
import transporte.dao.AlunoDAO;

@WebServlet("/confirmacao")
public class ConfirmacaoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private AlunoDAO alunoDAO = new AlunoDAO();
    private Gson gson = new Gson();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        try {
            HttpSession sessao = request.getSession(false);
            if (sessao == null) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); 
                response.getWriter().write("{\"mensagem\": \"Usuário não está logado.\"}");
                return;
            }

            ConfirmacaoRequest req = gson.fromJson(request.getReader(), ConfirmacaoRequest.class);
            boolean sucesso = alunoDAO.atualizarPresenca(req.alunoId, req.status);
            
            if (sucesso) {
                response.setStatus(HttpServletResponse.SC_OK);
                response.getWriter().write("{\"mensagem\": \"Presença atualizada com sucesso!\"}");
            } else {
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                response.getWriter().write("{\"mensagem\": \"Erro ao atualizar presença no banco.\"}");
            }
            
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"mensagem\": \"Erro interno no servidor: " + e.getMessage() + "\"}");
            e.printStackTrace();
        }
    }
    
    private static class ConfirmacaoRequest {
        long alunoId;
        boolean status;
    }
}