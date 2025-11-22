package transporte.aplicacao;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.google.gson.Gson;
import transporte.dao.ResponsavelDAO;
import transporte.entidades.Responsavel;

@WebServlet("/responsaveis/todos")
public class ListarResponsaveisServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private ResponsavelDAO responsavelDAO = new ResponsavelDAO();
    private Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        try {
            List<Responsavel> responsaveis = responsavelDAO.buscarTodosResponsaveis();
            String jsonResposta = gson.toJson(responsaveis);
            response.setStatus(HttpServletResponse.SC_OK);
            response.getWriter().write(jsonResposta);

        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"mensagem\": \"Erro interno ao listar responsáveis: " + e.getMessage() + "\"}");
            e.printStackTrace();
        }
    }
}