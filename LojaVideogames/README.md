Perfeito! Agora que você já tem todos os arquivos do projeto, o teste é simples. Vou te dar um passo a passo passo a passo para rodar e testar tudo corretamente com Maven e JavaFX 25.

1️⃣ Preparar o banco de dados MySQL

Antes de tudo, você precisa criar as tabelas no MySQL.

create database loja_games;
use loja_games;
CREATE TABLE Usuario (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    senha VARCHAR(50) NOT NULL
);


CREATE TABLE Jogo (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    plataforma VARCHAR(50) NOT NULL,
    preco DECIMAL(10,2) NOT NULL
);

select * from Usuario;
select * from Jogo;

2️⃣ Configurar DBUtil.java (conexão)
package app.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
    private static final String URL = "jdbc:mysql://localhost:3306/loja_games";
    private static final String USER = "root"; // altere para seu usuário
    private static final String PASSWORD = ""; // altere para sua senha

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}

3️⃣ Rodar o projeto no terminal com Maven
Passo 1 – Limpar e instalar dependências

mvn clean install


Isso vai baixar JavaFX 25, MySQL Connector e plugin JavaFX.

Passo 2 – Rodar com o plugin JavaFX
mvn javafx:run


Isso vai abrir a tela principal com abas Usuários e Jogos.