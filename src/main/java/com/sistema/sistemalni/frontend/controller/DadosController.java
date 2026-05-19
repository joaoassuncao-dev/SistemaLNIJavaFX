package com.sistema.sistemalni.frontend.controller;

import com.sistema.sistemalni.backend.model.entity.DadosEntity;
import com.sistema.sistemalni.frontend.util.ExcelTableCell;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.function.Consumer;

@Data
@Component
@RequiredArgsConstructor
public class DadosController implements Initializable {

//    private final DadosService service;
    //    private final TipoService tipoService;
//    private DadosView view;

    @FXML
    private TableView<DadosEntity> tabelaDados;
    @FXML
    private TableColumn<DadosEntity, String> eixoHorizontal;
    @FXML
    private TableColumn<DadosEntity, String> eixoVertical;
    @FXML
    private TableColumn<DadosEntity, String> tipoVariavel;
    @FXML
    private TableColumn<DadosEntity, String> tipoGrafico;
    @FXML
    private TableColumn<DadosEntity, String> classeGrafico;
    @FXML
    private Button botaoCadastrar;
    @FXML
    private Button botaoExcluir;
    @FXML
    private Button botaoAlterar;
    @FXML
    private Button botaoBuscar;

    private Consumer<Object> formularioCallback;

    private ObservableList<DadosEntity> listaDados = FXCollections.observableArrayList();
    private FilteredList<DadosEntity> listaFiltrada;

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        eixoHorizontal.setCellValueFactory(new PropertyValueFactory<>("eixoHorizontal"));
        eixoHorizontal.setCellFactory(ExcelTableCell.forTableColumn());
        eixoVertical.setCellValueFactory(new PropertyValueFactory<>("eixoVertical"));
        eixoVertical.setCellFactory(ExcelTableCell.forTableColumn());
        tipoVariavel.setCellValueFactory(new PropertyValueFactory<>("tipoVariavel"));
        tipoVariavel.setCellFactory(ExcelTableCell.forTableColumn());
        tipoGrafico.setCellValueFactory(new PropertyValueFactory<>("tipoGrafico"));
        tipoGrafico.setCellFactory(ExcelTableCell.forTableColumn());
        classeGrafico.setCellValueFactory(new PropertyValueFactory<>("classeGrafico"));
        classeGrafico.setCellFactory(ExcelTableCell.forTableColumn());

        eixoHorizontal.setOnEditCommit(event -> {
            event.getRowValue().getEixoHorizontal().set(event.getNewValue());
        });

        eixoVertical.setOnEditCommit(event -> {
            event.getRowValue().getEixoVertical().set(event.getNewValue());
        });

        tipoVariavel.setOnEditCommit(event -> {
            event.getRowValue().getTipoVariavel().set(event.getNewValue());
        });

        tipoGrafico.setOnEditCommit(event -> {
            event.getRowValue().getTipoGrafico().set(event.getNewValue());
        });

        classeGrafico.setOnEditCommit(event -> {
            event.getRowValue().getClasseGrafico().set(event.getNewValue());
        });
        
        tabelaDados.setPlaceholder(new Label("Nenhum Dado Cadastrado"));

        listaFiltrada = new FilteredList<>(listaDados, p -> true);

        SortedList<DadosEntity> listaOrdenada = new SortedList<>(listaFiltrada);
        listaOrdenada.comparatorProperty().bind(tabelaDados.comparatorProperty());

        tabelaDados.setItems(listaDados);
    }


    @FXML
    private void cadastrarDados() {

        if (formularioCallback != null) {
            formularioCallback.accept(null);
        }

    }

    @FXML
    private void excluirDados() {

        DadosEntity linhaSelecionada = tabelaDados.getSelectionModel().getSelectedItem();

        if (linhaSelecionada != null) {
            tabelaDados.getItems().remove(linhaSelecionada);
        }

    }

    @FXML
    private void alterarDados() {

        System.out.println("Alterar Dados");

    }

    @FXML
    private void buscarDados() {

        System.out.println("Buscar Dados");

    }

    public void receberDadosSalvos(Object[] dado) {

        DadosEntity dadosEntity = DadosEntity.builder()
                .eixoHorizontal((SimpleStringProperty) dado[0])
                .eixoVertical((SimpleStringProperty) dado[1])
                .tipoVariavel((SimpleStringProperty) dado[2])
                .tipoGrafico((SimpleStringProperty) dado[3])
                .classeGrafico((SimpleStringProperty) dado[4])
                .build();

        System.out.println(dadosEntity.getEixoHorizontal());

        listaDados.add(dadosEntity);

//        tabelaDados.getItems().add(dadosEntity);

    }

}
