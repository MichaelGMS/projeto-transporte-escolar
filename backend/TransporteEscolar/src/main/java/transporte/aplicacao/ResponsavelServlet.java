package transporte.aplicacao;

import java.io.IOException;
import com.google.gson.Gson;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import transporte.dao.ResponsavelDAO;
import transporte.entidades.Responsavel;

@WebServlet("/responsavel")
public class ResponsavelServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final ResponsavelDAO responsavelDAO = new ResponsavelDAO();
    private final Gson gson = new Gson();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        try {
            Responsavel r = gson.fromJson(request.getReader(), Responsavel.class);

            if (r == null || r.getNome() == null || r.getEmail() == null || r.getSenha() == null) {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                response.getWriter().write("{\"mensagem\":\"Dados inválidos.\"}");
                return;
            }

            boolean ok = responsavelDAO.cadastrarResponsavel(r);
            if (ok) {
                response.setStatus(HttpServletResponse.SC_CREATED);
                response.getWriter().write("{\"mensagem\":\"Responsável cadastrado.\"}");
            } else {
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                response.getWriter().write("{\"mensagem\":\"Erro ao cadastrar responsável.\"}");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"mensagem\":\"Erro interno no servidor.\"}");
        }
    }

}
