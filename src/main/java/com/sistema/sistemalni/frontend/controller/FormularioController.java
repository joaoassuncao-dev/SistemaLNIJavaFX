package com.sistema.sistemalni.frontend.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.function.Consumer;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FormularioController implements Initializable {

    @FXML
    private TextField txtEixoH;
    @FXML
    private TextField txtEixoV;
    @FXML
    private TextField txtClasseG;
    @FXML
    private ComboBox comboTipoG;
    @FXML
    private ComboBox comboTipoV;
    @FXML
    private TextField txtTipo;
    @FXML
    private TextField txtDescricao;
    @FXML
    private TextField txtTitulo;
    @FXML
    private Button btnSalvar;
    @FXML
    private Button btnCancelar;

//    private TipoService tipoService;

    @FXML
    private DadosController dadosController;
    @FXML
    private TipoController tipoController;

    //    private ModoFormulario modoAtual;
    private String tipoFormularioAtual;
    private Object itemAtual;
    private Consumer<Object[]> onSalvarCallback;

    public FormularioController(DadosController dadosController, TipoController tipoController) {
        this.dadosController = dadosController;
        this.tipoController = tipoController;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
    }

    public void configurarFormulario(String tipoFormulario, Object item) {

        this.tipoFormularioAtual = tipoFormulario;
        this.itemAtual = item;

        if (tipoFormulario.equals("Dados")) {
            configurarFormularioDados();
        } else if (tipoFormulario.equals("Tipos")) {
            configurarFormularioTipos();
        }

    }

    private void configurarFormularioDados() {

        ObservableList<Integer> variaveis = FXCollections.observableArrayList(
                1, 2
        );

        comboTipoV.setItems(variaveis);

        ObservableList<Integer> tiposGraficoes = FXCollections.observableArrayList(
                1, 2, 3, 4, 5
        );

        comboTipoG.setItems(tiposGraficoes);

    }

    private void configurarFormularioTipos() {

    }

    @FXML
    public void salvarDados() {

        Object[] dadosSalvos = null;

        boolean todosPreenchidos = false;

        Object[] valores = {
                txtEixoH.getText(),
                txtEixoH.getText(),
                txtClasseG.getText(),
                comboTipoG.getValue(),
                comboTipoV.getValue()
        };

        for (Object valor : valores) {

            if (valor == null || valor.toString().trim().isEmpty()) {

                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Campo Obrigatório");
                alert.setHeaderText(null);
                alert.setContentText("Todos os campos são obrigatórios!");
                alert.showAndWait();
                txtEixoV.requestFocus();
                todosPreenchidos = false;
                break;

            } else {

                todosPreenchidos = true;

            }

        }

        if (todosPreenchidos == true) {

            dadosSalvos = new Object[]{
                    new SimpleStringProperty(txtEixoH.getText()),
                    new SimpleStringProperty(txtEixoV.getText()),
                    new SimpleStringProperty(comboTipoG.getValue().toString()),
                    new SimpleStringProperty(comboTipoV.getValue().toString()),
                    new SimpleStringProperty(txtClasseG.getText())
            };

            System.out.println("Todos Preenchidos!");

            if (onSalvarCallback != null && dadosSalvos != null) {
                onSalvarCallback.accept(dadosSalvos);
            }

            cancelar();

        }

    }


    @FXML
    public void salvarTipos() {

        boolean todosPreenchidos = false;

        Object[] valores = {
                txtTipo.getText(),
                txtDescricao.getText(),
                txtTitulo.getText(),
        };

        for (Object valor : valores) {

            if (valor == null || valor.toString().trim().isEmpty()) {

                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Campo Obrigatório");
                alert.setHeaderText(null);
                alert.setContentText("Todos os campos são obrigatórios!");
                alert.showAndWait();
                txtEixoV.requestFocus();
                todosPreenchidos = false;
                break;

            } else {

                todosPreenchidos = true;

            }

        }

        if (todosPreenchidos) {

            System.out.println("Todos Preenchidos");
            cancelar();

        }

    }

    @FXML
    public void cancelar() {

        Stage stage = (Stage) btnCancelar.getScene().getWindow();
        stage.close();

    }

}
