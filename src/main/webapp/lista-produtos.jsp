<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Lista de Produtos</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="container">
    <h1>Estoque de Produtos</h1>

    <a href="form-cadastro.jsp" class="button button-add">Adicionar Novo Produto</a>

    <table>
        <thead>
        <tr>
            <th>ID</th>
            <th>Nome</th>
            <th>Preço</th>
            <th>Quantidade</th>
            <th>Ações</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="produto" items="${listaDeProdutos}">
            <tr>
                <td>${produto.id}</td>
                <td>${produto.nome}</td>
                <td>R$ ${produto.preco}</td>
                <td>${produto.quantidade}</td>
                <td>
                    <a href="produtos?action=edit&id=${produto.id}" class="button button-edit">Editar</a>
                    <form action="produtos" method="post" style="display:inline; margin-left: 5px;">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="${produto.id}">
                        <button type="submit" class="button button-delete">Excluir</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>

</body>
</html>