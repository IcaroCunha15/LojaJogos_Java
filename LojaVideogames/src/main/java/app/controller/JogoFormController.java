package app.controller; // Declara o pacote controller do projeto

import app.dao.JogoDAO; // Importa a classe JogoDAO para manipulação de dados
import app.model.Jogo; // Importa a classe Jogo
import javafx.fxml.FXML; // Importa a anotação @FXML para vincular elementos do FXML
import javafx.scene.control.TextField; // Importa TextField para capturar dados do usuário
import javafx.stage.Stage; // Importa Stage para manipular a janela

public class JogoFormController { // Controller do formulário de adicionar/editar jogos

    @FXML
    private TextField txtNome;
    // Campo de texto para o nome do jogo
    @FXML
    private TextField txtPlataforma;
    // Campo de texto para a plataforma do jogo
    @FXML
    private TextField txtPreco;
    // Campo de texto para o preço do jogo

    private JogoDAO jogoDAO;
    // Objeto DAO para manipulação de dados no banco
    private Jogo jogo;
    // Objeto Jogo que será editado ou criado

    public void setJogo(Jogo jogo) {
        // Método chamado pelo controller principal para passar o jogo selecionado
        this.jogo = jogo;
        // Armazena o jogo recebido
        if (jogo != null) {
            // Se o jogo não for nulo, preenche os campos com os dados existentes
            txtNome.setText(jogo.getNome());
            // Define o nome do jogo no campo de texto
            txtPlataforma.setText(jogo.getPlataforma());
            // Define a plataforma do jogo no campo de texto
            txtPreco.setText(String.valueOf(jogo.getPreco()));
            // Define o preço do jogo no campo de texto, convertendo para String
        }
    }

    @FXML
    public void initialize() {
        // Método chamado automaticamente após o carregamento do FXML
        jogoDAO = new JogoDAO();
        // Inicializa o DAO
    }

    @FXML
    private void salvarJogo() {
        // Método chamado ao clicar no botão Salvar
        if (jogo == null)
            jogo = new Jogo();
        // Se for um novo jogo, cria um objeto Jogo
        jogo.setNome(txtNome.getText());
        // Define o nome do jogo com o valor do campo de texto
        jogo.setPlataforma(txtPlataforma.getText());
        // Define a plataforma do jogo com o valor do campo de texto
        jogo.setPreco(Double.parseDouble(txtPreco.getText()));
        // Define o preço do jogo convertendo o valor do campo de texto para double

        if (jogo.getId() == 0)
            jogoDAO.adicionarJogo(jogo);
        // Se o ID for 0, adiciona um novo jogo no banco
        else
            jogoDAO.editarJogo(jogo);
        // Caso contrário, edita o jogo existente no banco

        fechar();
        // Fecha o formulário após salvar
    }

    @FXML
    private void cancelar() {
        // Método chamado ao clicar no botão Cancelar
        fechar();
        // Fecha o formulário sem salvar
    }

    private void fechar() {
        // Método para fechar a janela
        Stage stage = (Stage) txtNome.getScene().getWindow();
        // Obtém a janela atual a partir de um dos campos do formulário
        stage.close();
        // Fecha a janela
    }
}
