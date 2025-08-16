# Sistema de Controle de Estoque - Web

Este projeto é um sistema de controle de estoque desenvolvido como um projeto de estudo pessoal para aprimorar e demonstrar habilidades em desenvolvimento back-end com a plataforma Java.

Atualmente, a camada de acesso a dados (DAO) já possui a implementação completa do CRUD (Create, Read, Update, Delete). A interface web está em desenvolvimento, com a funcionalidade de listagem de produtos (Read) já implementada e visível.

## Tecnologias

* **Linguagem:** Java
* **Back-end:** Servlets, JSP, JSTL
* **Banco de Dados:** MySQL com JDBC
* **Build & Dependências:** Apache Maven
* **Servidor:** Apache Tomcat (via `tomcat7-maven-plugin`)
* **Versionamento:** Git & GitHub

## Como Executar Localmente

**Pré-requisitos:**
* Java JDK 8 ou superior
* Apache Maven
* MySQL Server

**Passos:**

1.  **Clone o repositório:**
    ```bash
    git clone https://github.com/lakkah/controle-estoque-web.git
    ```

2.  **Configure o Banco de Dados:**
    * Crie um banco de dados no seu MySQL chamado `estoque`.
    * Execute o seguinte script SQL para criar a tabela `produto`:
        ```sql
        USE estoque;
        CREATE TABLE produto (
            id INT AUTO_INCREMENT PRIMARY KEY,
            nome VARCHAR(255) NOT NULL,
            preco DOUBLE NOT NULL,
            quantidade INT NOT NULL
        );
        ```

3.  **Execute a Aplicação:**
    * Navegue até a pasta raiz do projeto pelo terminal.
    * Execute o comando Maven para iniciar o servidor Tomcat:
        ```bash
        mvn clean tomcat7:run
        ```

4.  **Acesse no Navegador:**
    * A aplicação estará disponível em `http://localhost:8080/controle-estoque-web`
    * Para ver a lista de produtos, acesse: `http://localhost:8080/controle-estoque-web/listar-produtos`

## Próximos Passos

O roadmap foca na construção da interface web (Servlets e JSPs) para expor as funcionalidades de Create, Update e Delete que já existem no back-end:
* Implementação do formulário e da lógica para **cadastrar** novos produtos.
* Desenvolvimento da funcionalidade de **editar** produtos existentes.
* Finalização com a funcionalidade de **excluir** um produto.

## Autor

**Marcos Lacaille**
* [LinkedIn](https://www.linkedin.com/in/marcoslacaille/)