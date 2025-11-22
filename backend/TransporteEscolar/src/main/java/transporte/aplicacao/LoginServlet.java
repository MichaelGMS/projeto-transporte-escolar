package transporte.aplicacao;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import com.google.gson.Gson;
import transporte.dao.MotoristaDAO;
import transporte.dao.ResponsavelDAO;
import transporte.entidades.Motorista;
import transporte.entidades.Responsavel;
import transporte.enums.TipoUsuario;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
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
            LoginRequest loginReq = gson.fromJson(request.getReader(), LoginRequest.class);
            Motorista motorista = motoristaDAO.buscarPorEmailESenha(loginReq.email, loginReq.senha);
            
            if (motorista != null) {
                HttpSession sessao = request.getSession(true);
                sessao.setAttribute("usuarioId", motorista.getId());
                sessao.setAttribute("tipoUsuarioNome", TipoUsuario.MOTORISTA.name()); 
                sessao.setAttribute("nomeUsuario", motorista.getNome());
                
                System.out.println("DEBUG LOGIN: Motorista logado. Tipo salvo na sessão: " + sessao.getAttribute("tipoUsuarioNome"));

                response.setStatus(HttpServletResponse.SC_OK);
                String jsonResposta = gson.toJson(new RespostaLogin(motorista.getId(), motorista.getNome(), TipoUsuario.MOTORISTA));
                response.getWriter().write(jsonResposta);
                return;
            }

            Responsavel responsavel = responsavelDAO.buscarPorEmailESenha(loginReq.email, loginReq.senha);
            
            if (responsavel != null) {
                HttpSession sessao = request.getSession(true);
                sessao.setAttribute("usuarioId", responsavel.getId());
                sessao.setAttribute("tipoUsuarioNome", TipoUsuario.RESPONSAVEL.name());
                sessao.setAttribute("nomeUsuario", responsavel.getNome());
                
                System.out.println("DEBUG LOGIN: Responsável logado. Tipo salvo na sessão: " + sessao.getAttribute("tipoUsuarioNome"));
                
                response.setStatus(HttpServletResponse.SC_OK);
                String jsonResposta = gson.toJson(new RespostaLogin(responsavel.getId(), responsavel.getNome(), TipoUsuario.RESPONSAVEL));
                response.getWriter().write(jsonResposta);
                return;
            }

            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("{\"mensagem\": \"E-mail ou senha inválidos.\"}");

        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"mensagem\": \"Erro interno no servidor: " + e.getMessage() + "\"}");
            e.printStackTrace();
        }
    }

    private static class LoginRequest {
        String email;
        String senha;
    }
    
    private static class RespostaLogin {
        Long id;
        String nome;
        TipoUsuario tipoUsuario;
        
        RespostaLogin(Long id, String nome, TipoUsuario tipo) {
            this.id = id;
            this.nome = nome;
            this.tipoUsuario = tipo;
        }
    }
}