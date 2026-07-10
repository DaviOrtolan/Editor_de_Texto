import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;

import javafx.scene.control.ToolBar;
import javafx.stage.FileChooser;

public class ProjetoEditorDeTexto extends Application {
    @Override
    public void start(Stage primaryStage) {
        // Criação do TextArea para o editor de texto
        TextArea areaEditavel = new TextArea();
         
        // Botão para salvar
        Button botao =  new Button("Salvar");
        botao.setOnAction(e -> salvarTexto(areaEditavel));

        // Barra de ferramentas com botão de salvar 
        ToolBar barraDeFerramentas = new ToolBar(botao);

        // Configuração do layout principal
        BorderPane borderPane = new BorderPane();
        borderPane.setTop(barraDeFerramentas);
        borderPane.setCenter(areaEditavel);

        // Configuração Scene e Stage
        Scene cena = new Scene(borderPane, 800, 600);
        primaryStage.setTitle("Editor de Texto");
        primaryStage.setScene(cena);
        primaryStage.show();
    }

    private void salvarTexto(TextArea textArea) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Salvar Arquivo de Texto");
        File file = fileChooser.showSaveDialog(null); // exibe a caixa de salvamento de arquivo para o usuário, para que ele escolha onde salvar o arquivo
        if (file != null) {
            try (PrintWriter writer = new PrintWriter(file)) { // escreve o conteúdo que o usário digitou, no arquivo
                writer.println(textArea.getText());
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}