package com.sistema.sistemalni.frontend;

import com.sistema.sistemalni.frontend.controller.DadosController;
import com.sistema.sistemalni.frontend.controller.FormularioController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class ChartApplication extends Application {

    private DadosController dadosController;

    @Override
    public void start(Stage stage) throws IOException {

        FXMLLoader mainLoader = new FXMLLoader(ChartApplication.class.getResource("/com/sistema/sistema/sistemalni/frontend/view/MainView.fxml"));
        Scene scene = new Scene(mainLoader.load(), 1280, 720);
        stage.setTitle("SistemaLNI");
        stage.setScene(scene);
        stage.show();

        FXMLLoader dadosLoader = new FXMLLoader(getClass().getResource("/com/sistema/sistema/sistemalni/frontend/view/DadosView.fxml"));
        Parent dadosRoot = dadosLoader.load();
        dadosController = dadosLoader.getController();

        FXMLLoader formDadosLoader = new FXMLLoader(getClass().getResource("/com/sistema/sistema/sistemalni/frontend/view/FormularioDados.fxml"));
        formDadosLoader.setControllerFactory(param -> {
            FormularioController formularioController = new FormularioController(dadosController, null);
            return formularioController;
        });

        Parent formDadosRoot = formDadosLoader.load();

    }

}
