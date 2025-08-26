package dao;

import jdbc.ConexaoBanco;
import model.Produto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {


    public void adicionarProduto(Produto produto) {
        String sql = "INSERT INTO produto (nome, preco, quantidade) VALUES (?, ?, ?)";
        Connection conexao = null;
        PreparedStatement ps = null;

        try {
            conexao = new ConexaoBanco().pegarConexao();
            ps = conexao.prepareStatement(sql);
            ps.setString(1, produto.getNome());
            ps.setDouble(2, produto.getPreco());
            ps.setInt(3, produto.getQuantidade());
            ps.execute();
            System.out.println("Produto adicionado com sucesso!");
        } catch (SQLException e) {
            System.err.println("Erro ao adicionar produto: " + e.getMessage());
            e.printStackTrace(); //debug
        } finally {
            fecharConexoes(conexao, ps, null);
        }
    }


    public List<Produto> listarProdutos() {
        String sql = "SELECT * FROM produto";
        List<Produto> produtos = new ArrayList<>();
        Connection conexao = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conexao = new ConexaoBanco().pegarConexao();
            ps = conexao.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Produto produto = new Produto();
                produto.setId(rs.getInt("id"));
                produto.setNome(rs.getString("nome"));
                produto.setPreco(rs.getDouble("preco"));
                produto.setQuantidade(rs.getInt("quantidade"));
                produtos.add(produto);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar produtos: " + e.getMessage());
            e.printStackTrace();
        } finally {
            fecharConexoes(conexao, ps, rs);
        }
        return produtos;
    }


    public void atualizarProduto(Produto produto) {
        String sql = "UPDATE produto SET nome = ?, preco = ?, quantidade = ? WHERE id = ?";
        Connection conexao = null;
        PreparedStatement ps = null;

        try {
            conexao = new ConexaoBanco().pegarConexao();
            ps = conexao.prepareStatement(sql);
            ps.setString(1, produto.getNome());
            ps.setDouble(2, produto.getPreco());
            ps.setInt(3, produto.getQuantidade());
            ps.setInt(4, produto.getId());
            ps.execute();
            System.out.println("Produto atualizado com sucesso!");
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar produto: " + e.getMessage());
            e.printStackTrace();
        } finally {
            fecharConexoes(conexao, ps, null);
        }
    }


    public void excluirProduto(int id) {
        String sql = "DELETE FROM produto WHERE id = ?";
        Connection conexao = null;
        PreparedStatement ps = null;

        try {
            conexao = new ConexaoBanco().pegarConexao();
            ps = conexao.prepareStatement(sql);
            ps.setInt(1, id);
            ps.execute();
            System.out.println("Produto excluído com sucesso!");
        } catch (SQLException e) {
            System.err.println("Erro ao excluir produto: " + e.getMessage());
            e.printStackTrace();
        } finally {
            fecharConexoes(conexao, ps, null);
        }
    }
    public Produto buscarPorId(int id) {
        String sql = "SELECT * FROM produto WHERE id = ?";
        Connection conexao = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        Produto produtoEncontrado = null;

        try {
            conexao = new ConexaoBanco().pegarConexao();
            ps = conexao.prepareStatement(sql);

            ps.setInt(1, id);
            rs = ps.executeQuery();

            if (rs.next()) {
                produtoEncontrado = new Produto();
                produtoEncontrado.setId(rs.getInt("id"));
                produtoEncontrado.setNome(rs.getString("nome"));
                produtoEncontrado.setPreco(rs.getDouble("preco"));
                produtoEncontrado.setQuantidade(rs.getInt("quantidade"));
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar produto por ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            fecharConexoes(conexao, ps, rs);
        }

        return produtoEncontrado;
    }

    private void fecharConexoes(Connection conexao, PreparedStatement ps, ResultSet rs) {
        try {
            if (rs != null) {
                rs.close();
            }
            if (ps != null) {
                ps.close();
            }
            if (conexao != null) {
                conexao.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}