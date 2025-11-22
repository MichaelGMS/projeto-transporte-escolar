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

@WebServlet("/aluno")
public class AlunoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private AlunoDAO alunoDAO = new AlunoDAO();
    private Gson gson = new Gson();

    private Aluno lerAlunoDoCorpo(HttpServletRequest request) throws IOException {
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = request.getReader().readLine()) != null) {
            sb.append(line);
        }
        return gson.fromJson(sb.toString(), Aluno.class);
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        HttpSession sessao = request.getSession(false);
        if (sessao == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); 
            response.getWriter().write("{\"mensagem\": \"Usuário não está logado.\"}");
            return;
        }
        
        Long usuarioId = (Long) sessao.getAttribute("usuarioId");
        String tipoUsuarioNome = (String) sessao.getAttribute("tipoUsuarioNome"); 

        try {
            List<Aluno> alunos = null;
            if ("RESPONSAVEL".equals(tipoUsuarioNome)) {
                alunos = alunoDAO.listarAlunosPorResponsavel(usuarioId);
            } else if ("MOTORISTA".equals(tipoUsuarioNome)) {
                alunos = alunoDAO.listarAlunosPorMotorista(usuarioId);
            }
            
            String jsonResposta = gson.toJson(alunos);
            response.setStatus(HttpServletResponse.SC_OK);
            response.getWriter().write(jsonResposta);
            
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"mensagem\": \"Erro ao buscar alunos: " + e.getMessage() + "\"}");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        HttpSession sessao = request.getSession(false);
        String tipoUsuarioNome = sessao != null ? (String) sessao.getAttribute("tipoUsuarioNome") : null;

        System.out.println("DEBUG ALUNO: Tipo de usuário lido da sessão: " + tipoUsuarioNome);

        if (!"MOTORISTA".equals(tipoUsuarioNome)) { 
            response.setStatus(HttpServletResponse.SC_FORBIDDEN); 
            response.getWriter().write("{\"mensagem\": \"Apenas motoristas podem cadastrar alunos.\"}");
            return;
        }
        
        Long motoristaId = (Long) sessao.getAttribute("usuarioId");
        
        try {
            Aluno aluno = lerAlunoDoCorpo(request);
            aluno.setMotoristaId(motoristaId);
            boolean sucesso = alunoDAO.cadastrarAluno(aluno);
            
            if (sucesso) {
                response.setStatus(HttpServletResponse.SC_CREATED);
                response.getWriter().write("{\"mensagem\": \"Aluno cadastrado com sucesso!\"}");
            } else {
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                response.getWriter().write("{\"mensagem\": \"Erro ao cadastrar aluno.\"}");
            }
            
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"mensagem\": \"Erro interno no servidor: " + e.getMessage() + "\"}");
            e.printStackTrace();
        }
    }

    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        try {
            Aluno aluno = lerAlunoDoCorpo(request);
            boolean sucesso = alunoDAO.editarAluno(aluno);
            
            if (sucesso) {
                response.setStatus(HttpServletResponse.SC_OK);
                response.getWriter().write("{\"mensagem\": \"Aluno editado com sucesso!\"}");
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                response.getWriter().write("{\"mensagem\": \"Falha ao editar aluno (ID não encontrado).\"}");
            }
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"mensagem\": \"Erro interno no servidor: " + e.getMessage() + "\"}");
        }
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        try {
            long idParaDeletar = Long.parseLong(request.getParameter("id"));
            boolean sucesso = alunoDAO.deletarAluno(idParaDeletar);
            
            if (sucesso) {
                response.setStatus(HttpServletResponse.SC_OK);
                response.getWriter().write("{\"mensagem\": \"Aluno deletado com sucesso!\"}");
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                response.getWriter().write("{\"mensagem\": \"Falha ao deletar (ID não encontrado).\"}");
            }
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"mensagem\": \"Erro interno no servidor: " + e.getMessage() + "\"}");
        }
    }
}