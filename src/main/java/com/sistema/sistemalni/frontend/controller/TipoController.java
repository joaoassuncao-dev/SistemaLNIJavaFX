package com.sistema.sistemalni.frontend.controller;

import com.sistema.sistemalni.backend.model.entity.TipoEntity;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import lombok.Data;
import org.springframework.stereotype.Component;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.function.Consumer;

@Data
@Component
//@RequiredArgsConstructor
public class TipoController implements Initializable {

    @FXML
    private Button botaoCadastrar;

    private boolean formularioAberto;

//    private final TipoService service;
//    private TiposView view;

    private Consumer<Object> formularioCallback;

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }

    @FXML
    private void cadastrarTipos() {

        if (formularioCallback != null) {
            formularioCallback.accept(null);
        }

    }

    public void receberTiposSalvos(Object data) {
        if (data instanceof TipoEntity) {
            TipoEntity dados = (TipoEntity) data;
//            tabelaTipos.getItems().add(dados);
        }
    }

//    private void alterarTipo() {
//
//        int linha = view.getLinhaSelecionada();
//        if (linha >= 0) {
//
//            List<TipoEntity> listaTipo = service.listarTodos();
//            TipoEntity tipo = listaTipo.get(linha);
//
//            Object[] valores = {
//
//                    tipo.getTipo(),
//                    tipo.getDescricao(),
//                    tipo.getTitulo()
//
//            };
//
//            Object[] novosValores = view.formularioCadastro(valores);
//
//            if (novosValores != null) {
//
//                tipo.setTipo(Integer.parseInt((String) novosValores[0]));
//                tipo.setDescricao((String) novosValores[1]);
//                tipo.setTitulo((String) novosValores[2]);
//
//            }
//            service.salvar(tipo);
//            carregarTipos();
//        }
//
//    }
//
//    private void excluirTipo() {
//
//        var lista = service.listarTodos();
//        lista.sort(null);
//        int linha = view.getLinhaSelecionada();
//        if (linha >= 0) {
//            TipoEntity tipoEntity = lista.get(linha);
//            int confirmar = JOptionPane.showConfirmDialog(view,
//                    "Excluir Tipo " + tipoEntity.getId() + "?",
//                    "Cofirmação", JOptionPane.YES_NO_OPTION);
//
//            if (confirmar == JOptionPane.YES_OPTION) {
//                service.excluir(tipoEntity.getId());
//                carregarTipos();
//            }
//
//        }
//
//    }
//
//    private void carregarTipos() {
//
//        var tipoEntities = service.listarTodos();
//        Object[][] tabela = new Object[tipoEntities.size()][4];
//
//        for (int i = 0; i < tipoEntities.size(); i++) {
//
//            TipoEntity t = tipoEntities.get(i);
//
//            System.out.println(t.getId());
//            System.out.println(t.getTipo());
//            System.out.println(t.getDescricao());
//            System.out.println(t.getTitulo());
//            tabela[i][0] = t.getId();
//            tabela[i][1] = t.getTipo();
//            tabela[i][2] = t.getDescricao();
//            tabela[i][3] = t.getTitulo();
//
//        }
//
//        view.atualizarTabela(tabela);
//    }

}
