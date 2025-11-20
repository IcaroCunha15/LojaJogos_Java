package app.controller; // Declara o pacote controller do projeto

import app.dao.JogoDAO; // Importa a classe JogoDAO para operações de banco
import app.model.Jogo; // Importa a classe Jogo
import javafx.collections.FXCollections; // Importa FXCollections para criar listas observáveis
import javafx.collections.ObservableList; // Importa ObservableList, lista que atualiza a tabela automaticamente
import javafx.fxml.FXML; // Importa a anotação @FXML para vincular elementos do FXML
import javafx.fxml.FXMLLoader; // Importa FXMLLoader para carregar arquivos FXML
import javafx.scene.Scene; // Importa Scene para criar a cena do formulário
import javafx.scene.control.*; // Importa controles JavaFX como TableView, TableColumn, etc.
import javafx.stage.Modality; // Importa Modality para definir janela modal
import javafx.stage.Stage; // Importa Stage, a janela do JavaFX

public class JogoController { // Controller da aba Jogos

    @FXML
    private TableView<Jogo> tabelaJogos;
    // Tabela que exibe os jogos cadastrados
    @FXML
    private TableColumn<Jogo, Integer> colId;
    // Coluna do ID do jogo
    @FXML
    private TableColumn<Jogo, String> colNome;
    // Coluna do nome do jogo
    @FXML
    private TableColumn<Jogo, String> colPlataforma;
    // Coluna da plataforma do jogo
    @FXML
    private TableColumn<Jogo, Double> colPreco;
    // Coluna do preço do jogo

    private JogoDAO jogoDAO;
    // Objeto DAO para manipulação de dados no banco

    @FXML
    public void initialize() {
        // Método chamado automaticamente após o carregamento do FXML
        jogoDAO = new JogoDAO();
        // Inicializa o DAO

        colId.setCellValueFactory(
                cell -> new javafx.beans.property.SimpleIntegerProperty(cell.getValue().getId()).asObject());
        // Vincula a coluna ID ao atributo id do objeto Jogo
        colNome.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getNome()));
        // Vincula a coluna Nome ao atributo nome do objeto Jogo
        colPlataforma.setCellValueFactory(
                cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getPlataforma()));
        // Vincula a coluna Plataforma ao atributo plataforma do objeto Jogo
        colPreco.setCellValueFactory(
                cell -> new javafx.beans.property.SimpleDoubleProperty(cell.getValue().getPreco()).asObject());
        // Vincula a coluna Preço ao atributo preco do objeto Jogo

        carregarJogos();
        // Carrega os jogos do banco e popula a tabela
    }

    private void carregarJogos() {
        // Método para atualizar a tabela com os jogos do banco
        ObservableList<Jogo> lista = FXCollections.observableArrayList(jogoDAO.getJogos());
        // Converte a lista de jogos do DAO em ObservableList
        tabelaJogos.setItems(lista);
        // Define a lista observável na tabela
    }

    @FXML
    private void adicionarJogo() {
        // Método chamado ao clicar no botão Adicionar
        abrirFormulario(null);
        // Abre o formulário vazio para cadastrar um novo jogo
    }

    @FXML
    private void editarJogo() {
        // Método chamado ao clicar no botão Editar
        Jogo selecionado = tabelaJogos.getSelectionModel().getSelectedItem();
        // Obtém o jogo selecionado na tabela
        if (selecionado != null)
            abrirFormulario(selecionado);
        // Se houver jogo selecionado, abre o formulário preenchido para edição
    }

    @FXML
    private void excluirJogo() {
        // Método chamado ao clicar no botão Excluir
        Jogo selecionado = tabelaJogos.getSelectionModel().getSelectedItem();
        // Obtém o jogo selecionado na tabela
        if (selecionado != null) {
            jogoDAO.excluirJogo(selecionado.getId());
            // Remove o jogo do banco
            carregarJogos();
            // Atualiza a tabela após exclusão
        }
    }

    private void abrirFormulario(Jogo jogo) {
        // Método que abre o formulário de adicionar/editar jogo
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/JogoForm.fxml"));
            // Carrega o FXML do formulário de jogo
            Stage stage = new Stage();
            // Cria uma nova janela (Stage)
            stage.setScene(new Scene(loader.load()));
            // Define a cena do Stage com o FXML carregado
            stage.initModality(Modality.APPLICATION_MODAL);
            // Define a janela como modal, bloqueando interação com a principal
            JogoFormController controller = loader.getController();
            // Obtém o controller do formulário
            controller.setJogo(jogo);
            // Passa o jogo para o formulário (null se for novo)
            stage.showAndWait();
            // Mostra a janela e espera até que seja fechada
            carregarJogos();
            // Atualiza a tabela de jogos após fechar o formulário
        } catch (Exception e) {
            e.printStackTrace();
            // Imprime erros caso ocorra algum problema ao abrir o formulário
        }
    }
}
