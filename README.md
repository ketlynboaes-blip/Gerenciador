# CRUD de Loja de Roupa

## Introdução

Bem-vindo ao projeto Java desenvolvido no Visual Studio Code (VS Code).

Este projeto consiste em um sistema CRUD para gerenciamento de fornecedores de uma loja de roupas, utilizando a biblioteca gráfica Swing e o banco de dados SQLite.

## Estrutura de Pastas

O projeto possui a seguinte organização:

```text
projeto/
├── src/
│   ├── Conexao.java
│   ├── App.java
│   ├── Fornecedor.java
│   └── FornecedorDAO.java
├── lib/
│   └── sqlite-jdbc-3.54.1.0.jar
├── bin/
├── .vscode/
│   └── settings.json
├── README.md
└── RELATORIO_LINHA_A_LINHA.md
```

- `src/`: pasta que contém os arquivos de código-fonte Java.
- `lib/`: pasta que contém a dependência JDBC do SQLite.
- `bin/`: pasta onde os arquivos compilados `.class` podem ser gerados.

## Gerenciamento de Dependências

O driver JDBC do SQLite está incluído na pasta `lib/`.

O arquivo `.vscode/settings.json` faz referência a `lib/**/*.jar`, permitindo que a extensão Java do Visual Studio Code reconheça e utilize essa dependência.

## Como Executar o Projeto

1. Instale o JDK (Java Development Kit), preferencialmente na versão 17 ou superior.
2. Abra a pasta `projeto` no Visual Studio Code.
3. Certifique-se de que a extensão Java Extension Pack esteja instalada.
4. Abra o arquivo `src/App.java` e clique em **Run (Executar)**, localizado acima do método `main`.
5. O arquivo do banco de dados `sistema.db` será criado automaticamente no diretório de execução quando a aplicação for iniciada.

## Funcionalidades do CRUD

O sistema possui as seguintes funcionalidades:

- **Create (Cadastrar):** permite registrar um novo fornecedor.
- **Read (Consultar):** exibe os registros salvos em uma lista selecionável, mostrando o ID de cada registro e seu nome ou título principal.
- **Update (Atualizar):** permite selecionar um fornecedor na lista, editar suas informações e salvar as alterações.
- **Delete (Excluir):** permite selecionar um registro e confirmar sua exclusão.

### Observações

- O ID do fornecedor é gerado automaticamente pelo SQLite e não pode ser editado pelo usuário.
- Os campos de data devem utilizar o formato `YYYY-MM-DD` (ano-mês-dia).

## Documentação Complementar

Os arquivos `RELATORIO_LINHA_A_LINHA.md` e `RELATORIO_LINHA_A_LINHA.pdf` apresentam explicações detalhadas de cada linha não vazia dos arquivos de código-fonte Java do projeto.

Esses documentos servem como material de apoio para compreender o funcionamento e a implementação do sistema.
