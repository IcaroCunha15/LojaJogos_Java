package app; // Declara o pacote onde esta classe Main está localizada

import javafx.application.Application; // Importa a classe base para aplicações JavaFX
import javafx.fxml.FXMLLoader; // Importa a classe para carregar arquivos FXML
import javafx.scene.Scene; // Importa a classe Scene que representa a cena principal
import javafx.scene.control.Tab; // Importa a classe Tab para criar abas
import javafx.scene.control.TabPane; // Importa a classe TabPane que contém várias abas
import javafx.scene.layout.AnchorPane; // Importa a classe AnchorPane, um tipo de layout
import javafx.stage.Stage; // Importa a classe Stage, a janela principal do JavaFX

public class Main extends Application { // Classe principal que estende Application para JavaFX

    @Override
    public void start(Stage primaryStage) { // Método principal que inicia a aplicação
        try {
            // Criar TabPane
            TabPane tabPane = new TabPane(); // Cria um container de abas

            // Aba Usuários
            Tab tabUsuarios = new Tab("Usuários"); // Cria uma aba com o título "Usuários"
            AnchorPane usuariosPane = FXMLLoader.load(getClass().getResource("/fxml/UsuarioView.fxml"));
            // Carrega o arquivo FXML da interface de usuários
            tabUsuarios.setContent(usuariosPane); // Define o conteúdo da aba como o AnchorPane carregado
            tabUsuarios.setClosable(false); // Impede que a aba seja fechada pelo usuário

            // Aba Jogos
            Tab tabJogos = new Tab("Jogos"); // Cria uma aba com o título "Jogos"
            AnchorPane jogosPane = FXMLLoader.load(getClass().getResource("/fxml/JogoView.fxml"));
            // Carrega o arquivo FXML da interface de jogos
            tabJogos.setContent(jogosPane); // Define o conteúdo da aba como o AnchorPane carregado
            tabJogos.setClosable(false); // Impede que a aba seja fechada pelo usuário

            // Adicionar abas
            tabPane.getTabs().addAll(tabUsuarios, tabJogos);
            // Adiciona as abas Usuários e Jogos ao TabPane

            // Criar cena principal
            Scene scene = new Scene(tabPane, 700, 500);
            // Cria a cena principal com o TabPane e dimensões 700x500
            primaryStage.setScene(scene); // Define a cena no palco principal
            primaryStage.setTitle("Loja de Videogames"); // Define o título da janela
            primaryStage.show(); // Exibe a janela principal
        } catch (Exception e) {
            e.printStackTrace(); // Caso ocorra algum erro, imprime o stack trace no console
        }
    }

    public static void main(String[] args) { // Método main que inicia a aplicação JavaFX
        launch(args); // Chama o método launch para iniciar a aplicação
    }
}
