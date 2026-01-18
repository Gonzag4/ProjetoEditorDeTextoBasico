package com.application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import java.io.File;

import java.io.PrintWriter; // para escrever o arquivo no sistema operacional
import javafx.scene.control.ToolBar; // para criar barrar dde ferramentas com funcionalidades
import javafx.stage.FileChooser; // para abrir a janela de salvar

public class ProjetoEditorDeTextoBasico extends Application{

    @Override
    public void start(Stage palco){

        //criação do texto area para o editor de texto
        TextArea botaoEditavel = new TextArea();

        //Botão para salvar o texto
        Button botaoSalvar = new Button("Salvar");
        botaoSalvar.setOnAction(e -> salvarTexto(botaoEditavel));

        //barras de ferramentas com o botão de salvar
        ToolBar barraDeFerramentas = new ToolBar(botaoSalvar);

        //configura layout principal
        BorderPane borderPane = new BorderPane();
        borderPane.setTop(barraDeFerramentas);
        borderPane.setCenter(botaoEditavel);

        // Configuração da cena e do palco
        Scene cena = new Scene(borderPane, 800, 600);
        palco.setTitle("Editor de Texto Básico");
        palco.setScene(cena);
        palco.show();
    }

    private void salvarTexto(TextArea textArea) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Salvar arquivo de texto");
        File file = fileChooser.showOpenDialog(null); // permite que o  usuario selecione um local pra salvar o arquivo
        if (file != null){
            try (PrintWriter writer = new PrintWriter(file)){
                writer.println(textArea.getText()); // vai escrever o conteudo que o usuario digitou no textArea no arquivo
            } catch (Exception e ){
                System.out.println(e.getMessage());
            }
        }

    }

    public static void main(String[] args) {
        launch(args);
    }
}