<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Cadastro de Novo Produto</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="container">
    <h1>Cadastrar Novo Produto</h1>

    <form action="produtos" method="post">
        <div class="form-group">
            <label for="nome">Nome do Produto:</label>
            <input type="text" id="nome" name="nome" required>
        </div>
        <div class="form-group">
            <label for="preco">Preço (ex: 150.50):</label>
            <input type="number" step="0.01" id="preco" name="preco" required>
        </div>
        <div class="form-group">
            <label for="quantidade">Quantidade:</label>
            <input type="number" id="quantidade" name="quantidade" required>
        </div>

        <button type="submit" class="button">Salvar Produto</button>
    </form>

    <br>
    <a href="produtos">Voltar para a lista</a>
</div>

</body>
</html>