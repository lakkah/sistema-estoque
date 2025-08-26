package controller;

import dao.ProdutoDAO;
import model.Produto;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/produtos")
public class ProdutoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("edit".equals(action)) {
            prepararEdicao(request, response);
        }
        else {
            listarTodos(request, response);
        }
    }

    private void listarTodos(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            ProdutoDAO dao = new ProdutoDAO();
            List<Produto> produtos = dao.listarProdutos();
            request.setAttribute("listaDeProdutos", produtos);
            RequestDispatcher dispatcher = request.getRequestDispatcher("/lista-produtos.jsp");
            dispatcher.forward(request, response);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    private void prepararEdicao(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            ProdutoDAO dao = new ProdutoDAO();
            Produto produto = dao.buscarPorId(id);
            request.setAttribute("produto", produto);
            RequestDispatcher dispatcher = request.getRequestDispatcher("/form-edicao.jsp");
            dispatcher.forward(request, response);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String action = request.getParameter("action");

        if (action == null) {
            action = "create";
        }

        try {
            ProdutoDAO dao = new ProdutoDAO();

            switch (action) {
                case "update":

                    int idUpdate = Integer.parseInt(request.getParameter("id"));
                    String nomeUpdate = request.getParameter("nome");
                    double precoUpdate = Double.parseDouble(request.getParameter("preco"));
                    int qtdUpdate = Integer.parseInt(request.getParameter("quantidade"));

                    Produto produtoAtualizado = new Produto(idUpdate, nomeUpdate, precoUpdate, qtdUpdate);
                    dao.atualizarProduto(produtoAtualizado);
                    System.out.println("Produto ID " + idUpdate + " atualizado com sucesso.");
                    break;

                case "delete":

                    int idDelete = Integer.parseInt(request.getParameter("id"));
                    dao.excluirProduto(idDelete);
                    System.out.println("Produto ID " + idDelete + " excluído com sucesso.");
                    break;

                default:

                    String nomeCreate = request.getParameter("nome");
                    double precoCreate = Double.parseDouble(request.getParameter("preco"));
                    int qtdCreate = Integer.parseInt(request.getParameter("quantidade"));

                    Produto novoProduto = new Produto(nomeCreate, precoCreate, qtdCreate);
                    dao.adicionarProduto(novoProduto);
                    System.out.println("Produto salvo com sucesso: " + nomeCreate);
                    break;
            }

        } catch (Exception e) {
            System.err.println("Erro ao processar ação no doPost: " + e.getMessage());
            e.printStackTrace();

        }


        response.sendRedirect("produtos");
    }
}