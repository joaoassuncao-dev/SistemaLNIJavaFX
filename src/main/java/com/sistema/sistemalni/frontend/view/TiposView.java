package com.sistema.sistemalni.frontend.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public class TiposView extends JPanel {

    private JTable tabelaGraficos;
    private DefaultTableModel modeloTabela;
    private JButton botaoCadastrar;
    private JButton botaoAlterar;
    private JButton botaoExcluir;
    private JButton botaoBuscar;

    public TiposView() {
        setLayout(new BorderLayout());

        //Tabela de Dados
        String[] colunas = {"ID", "Tipo", "Descrição", "Título do Gráfico"};
        modeloTabela = new DefaultTableModel(colunas, 0);
        tabelaGraficos = new JTable(modeloTabela);
        JScrollPane painelTabela = new JScrollPane(tabelaGraficos);

        //Painel de Botões
        JPanel painelBotoes = new JPanel();
        botaoCadastrar = new JButton("Cadastrar");
        botaoAlterar = new JButton("Alterar");
        botaoExcluir = new JButton("Excluir");
        painelBotoes.add(botaoCadastrar);
        painelBotoes.add(botaoAlterar);
        painelBotoes.add(botaoExcluir);

        //Painel de Busca
        JPanel painelBusca = new JPanel();
        botaoBuscar = new JButton("Buscar");
        painelBusca.add(botaoBuscar);

        add(painelTabela, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);
        add(painelBusca, BorderLayout.NORTH);
    }

    public Object[] formularioCadastro(Object[] valores) {

        JTextField txtTipo = new JTextField(valores != null ? valores[0].toString() : "");
        JTextField txtDescricao = new JTextField(valores != null ? valores[1].toString() : "");
        JTextField txtTitulo = new JTextField(valores != null ? valores[2].toString() : "");

        Object[] estruturaFormulario = {
                "Tipo", txtTipo,
                "Descrição:", txtDescricao,
                "Título:", txtTitulo
        };

        int opcao = JOptionPane.showConfirmDialog(null, estruturaFormulario, "Novo Gráfico", JOptionPane.OK_CANCEL_OPTION);

        if (opcao == JOptionPane.OK_OPTION) {
            return new Object[]{

                    txtTipo.getText(),
                    txtDescricao.getText(),
                    txtTitulo.getText()

            };

        }
        return null;
    }

    public void atualizarTabela(Object[][] info) {
        modeloTabela.setRowCount(0);
        for (Object[] linha : info) {
            modeloTabela.addRow(linha);
        }
    }

    public void onCarregar(Runnable action) {

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                action.run();
            }
        });

    }

    public JButton getBotaoAlterar() {
        return botaoAlterar;
    }

    public JButton getBotaoCadastrar() {
        return botaoCadastrar;
    }

    public JButton getBotaoExcluir() {
        return botaoExcluir;
    }

    public int getLinhaSelecionada() {
        return tabelaGraficos.getSelectedRow();
    }

}


