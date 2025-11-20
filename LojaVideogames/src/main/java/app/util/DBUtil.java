package app.util; // Declara o pacote utilitário do projeto

import java.sql.Connection; // Importa a classe Connection para gerenciar conexões com o banco
import java.sql.DriverManager; // Importa a classe DriverManager para criar conexões JDBC
import java.sql.SQLException; // Importa a exceção SQLException para tratamento de erros de banco

public class DBUtil { // Classe utilitária para gerenciar conexões com o banco de dados

    private static final String URL = "jdbc:mysql://localhost:3306/loja_games";
    // URL de conexão com o banco MySQL (host, porta e nome do banco)

    private static final String USER = "root"; // Usuário do banco de dados (alterar conforme necessário)
    private static final String PASSWORD = ""; // Senha do banco de dados (alterar conforme necessário)

    public static Connection getConnection() throws SQLException {
        // Método público que retorna uma conexão com o banco de dados
        return DriverManager.getConnection(URL, USER, PASSWORD);
        // Cria e retorna a conexão usando URL, usuário e senha
    }
}
