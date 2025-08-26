# Sistema de Controle de Estoque - Web

Este projeto é um sistema de controle de estoque desenvolvido como um projeto de estudo pessoal para aprimorar e demonstrar habilidades em desenvolvimento back-end com a plataforma Java.

O sistema implementa as quatro operações fundamentais de um CRUD (Create, Read, Update, Delete) para produtos. O código foi construído com foco em boas práticas, como a separação de responsabilidades em camadas (MVC e DAO), o uso de um filtro para controle de codificação de caracteres e a refatoração do código para maior clareza e manutenção.

##  Funcionalidades

- [x] **Listagem (Read):** Exibe todos os produtos do estoque em uma tabela.
- [x] **Cadastro (Create):** Permite a adição de novos produtos através de um formulário web.
- [x] **Edição (Update):** Permite a alteração dos dados de um produto existente.
- [x] **Exclusão (Delete):** Permite a remoção de um produto do estoque.
- [x] **Front-end Organizado:** O CSS da aplicação foi externalizado para um arquivo separado, seguindo as melhores práticas.

## Tecnologias

* **Linguagem:** Java
* **Back-end:** Servlets, JSP, JSTL, Filters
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
    git clone https://github.com/lakkah/sistema-estoque.git 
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
    * A aplicação estará disponível em `http://localhost:8080/sistema-estoque` (Note que mudei o `path` aqui para corresponder ao nome do repositório, veja a dica abaixo).

##  Próximos Passos

O roadmap para futuras versões inclui:
* Implementar um campo de busca para filtrar produtos por nome.
* Adicionar validação de formulário no lado do servidor para maior segurança.
* Refatorar a atualização da tabela para usar AJAX, proporcionando uma experiência mais fluida para o usuário.
* Adicionar um sistema de categorias para os produtos.

##  Autor

**Marcos Lacaille**
* [LinkedIn](https://www.linkedin.com/in/marcoslacaille/)