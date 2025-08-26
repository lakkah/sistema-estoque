<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Edição de Produto</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="container">
    <h1>Editar Produto</h1>

    <form action="produtos" method="post">

        <input type="hidden" name="action" value="update">
        <input type="hidden" name="id" value="${produto.id}">

        <div class="form-group">
            <label for="nome">Nome do Produto:</label>
            <input type="text" id="nome" name="nome" value="${produto.nome}" required>
        </div>
        <div class="form-group">
            <label for="preco">Preço:</label>
            <input type="number" step="0.01" id="preco" name="preco" value="${produto.preco}" required>
        </div>
        <div class="form-group">
            <label for="quantidade">Quantidade:</label>
            <input type="number" id="quantidade" name="quantidade" value="${produto.quantidade}" required>
        </div>

        <button type="submit" class="button">Salvar Alterações</button>
    </form>

    <br>
    <a href="produtos">Cancelar e Voltar para a lista</a>
</div>

</body>
</html>