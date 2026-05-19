package com.sistema.sistemalni.frontend.util;

import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TextField;
import javafx.util.Callback;

public class ExcelTableCell<T> extends TableCell<T, String> {

    private TextField textField;

    public static <T> Callback<TableColumn<T, String>, TableCell<T, String>> forTableColumn() {
        return column -> new ExcelTableCell<>();
    }

    @Override
    public void startEdit() {
        super.startEdit();

        if (textField == null) {
            criarTextField();
        }

        textField.setText(getString());
        setGraphic(textField);
        setText(null);
        textField.requestFocus();
        textField.selectAll();
    }

    @Override
    public void cancelEdit() {
        super.cancelEdit();
        setText(getString());
        setGraphic(null);
    }

    @Override
    public void updateItem(String item, boolean empty) {
        super.updateItem(item, empty);

        if (empty) {
            setText(null);
            setGraphic(null);
        } else {
            if (isEditing()) {
                if (textField != null) textField.setText(getString());
                setGraphic(textField);
                setText(null);
            } else {
                setText(getString());
                setGraphic(null);
            }
        }
    }

    private void criarTextField() {
        textField = new TextField();

        // ✅ Confirma ao perder foco (igual Excel)
        textField.focusedProperty().addListener((obs, wasFocused, isNowFocused) -> {
            if (!isNowFocused && isEditing()) {
                commitEdit(textField.getText());
            }
        });

        textField.setOnKeyPressed(event -> {
            switch (event.getCode()) {

                case ENTER -> {
                    // ✅ Enter — confirma e vai para linha de baixo
                    commitEdit(textField.getText());
                    moverParaProximaLinha();
                }
                case TAB -> {
                    // ✅ Tab — confirma e vai para próxima coluna
                    commitEdit(textField.getText());
                    moverParaProximaColuna(event.isShiftDown());
                    event.consume();
                }
                case ESCAPE -> {
                    // ✅ Esc — cancela edição
                    cancelEdit();
                }
            }
        });
    }

    private void moverParaProximaColuna(boolean voltar) {
        var tabela = getTableView();
        var colunas = tabela.getColumns();
        int colunaAtual = colunas.indexOf(getTableColumn());
        int proximaColuna = voltar ? colunaAtual - 1 : colunaAtual + 1;

        if (proximaColuna >= 0 && proximaColuna < colunas.size()) {
            tabela.getSelectionModel().select(getIndex(), colunas.get(proximaColuna));
            tabela.edit(getIndex(), colunas.get(proximaColuna));
        }
    }

    private void moverParaProximaLinha() {
        var tabela = getTableView();
        int proximaLinha = getIndex() + 1;

        if (proximaLinha < tabela.getItems().size()) {
            tabela.getSelectionModel().select(proximaLinha, getTableColumn());
            tabela.edit(proximaLinha, getTableColumn());
        }
    }

    private String getString() {
        return getItem() == null ? "" : getItem();
    }
}