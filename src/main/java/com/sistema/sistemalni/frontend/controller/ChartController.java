package com.sistema.sistemalni.frontend.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;
import lombok.Getter;
import lombok.Setter;

import java.io.IOException;
import java.net.URL;
import java.util.Arrays;
import java.util.ResourceBundle;

@Getter
@Setter
public class ChartController implements Initializable {

    @FXML
    private DadosController dadosController;
    @FXML
    private TipoController tiposController;

    private Stage formularioStage;

    private FXMLLoader formularioDadosLoader;
    private FXMLLoader formularioTiposLoader;

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        carregarFormularios();
        configurarCallbacks();

    }

    private void carregarFormularios() {

        try {

            formularioDadosLoader = new FXMLLoader(
                    getClass().getResource("/com/sistema/sistema/sistemalni/frontend/view/FormularioDados.fxml")
            );

            formularioTiposLoader = new FXMLLoader(
                    getClass().getResource("/com/sistema/sistema/sistemalni/frontend/view/FormularioTipos.fxml")
            );

            formularioStage = new Stage();
            formularioStage.initModality(Modality.APPLICATION_MODAL);
            formularioStage.setScene(new Scene(new Group()));

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    private void configurarCallbacks() {

        dadosController.setFormularioCallback((item) -> {
            abrirFormulario(formularioDadosLoader, "Dados", item);
        });

        tiposController.setFormularioCallback((item) -> {
            abrirFormulario(formularioTiposLoader, "Tipos", item);
        });
    }

    private FXMLLoader createLoader(FXMLLoader loader) throws IOException {

        FXMLLoader newLoader = new FXMLLoader(loader.getLocation());
        newLoader.load();
        return newLoader;

    }

    private void abrirFormulario(FXMLLoader loader, String tipoFormulario, Object item) {
        try {
            FXMLLoader newLoader = createLoader(loader);
            FormularioController formularioController = newLoader.getController();

            formularioController.configurarFormulario(tipoFormulario, item);

            formularioController.setOnSalvarCallback(data -> {
                if (tipoFormulario.equals("Dados")) {
                    System.out.println("Dados " + Arrays.toString(data));
                    dadosController.receberDadosSalvos(data);
                } else {
//                    tiposController.receberDadosSalvos(data);
                }
                formularioStage.hide();
            });

            formularioStage.getScene().setRoot(newLoader.getRoot());
            formularioStage.showAndWait();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}
