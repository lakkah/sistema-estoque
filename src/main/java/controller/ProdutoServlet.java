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

@WebServlet("/listar-produtos")
public class ProdutoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
                            throws ServletException, IOException
    {


    try {
        ProdutoDAO dao = new ProdutoDAO();
        List<Produto> produtos = dao.listarProdutos();

        request.setAttribute("listaDeProdutos", produtos);
    }
    catch (Exception e) {
        System.err.println("Erro ao buscar a lista de produtos: " + e.getMessage());
        e.printStackTrace();
    }

        RequestDispatcher dispatcher = request.getRequestDispatcher("/lista-produtos.jsp");
        dispatcher.forward(request, response);
    }

}