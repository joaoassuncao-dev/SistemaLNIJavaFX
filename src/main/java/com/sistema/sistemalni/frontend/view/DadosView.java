package com.sistema.sistemalni.frontend.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public class DadosView extends JPanel {

    private JTable tabelaDados;
    private DefaultTableModel modeloTabela;
    private JButton botaoCadastrar;
    private JButton botaoAlterar;
    private JButton botaoExcluir;

    public DadosView() {
        setLayout(new BorderLayout());

        //Tabela de Dados
        String[] colunas = {"ID", "Eixo Horizontal", "Eixo Vertical", "Tipo Variável", "Gráfico", "Classe"};
        modeloTabela = new DefaultTableModel(colunas, 0);
        tabelaDados = new JTable(modeloTabela);
        JScrollPane painelTabela = new JScrollPane(tabelaDados);

        //Painel de Botões
        JPanel painelBotoes = new JPanel();
        botaoCadastrar = new JButton("Cadastrar");
        botaoAlterar = new JButton("Alterar");
        botaoExcluir = new JButton("Excluir");
        painelBotoes.add(botaoCadastrar);
        painelBotoes.add(botaoAlterar);
        painelBotoes.add(botaoExcluir);

        add(painelTabela, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);
    }

    public void onCarregar(Runnable action) {

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                action.run();
            }
        });

    }

    public Object[] formularioCadastro(Object[] listaGraficos, Integer[] variaveis, Object[] valores) {

        JTextField txtEixoHorizontal = new JTextField(valores != null ? valores[1].toString() : "");
        JTextField txtEixoVertical = new JTextField(valores != null ? valores[2].toString() : "");
        JTextField txtClasse = new JTextField(valores != null ? valores[5].toString() : "");

        JComboBox<Integer> campoVariavel = new JComboBox<>(variaveis);
        JComboBox<Object> campoGrafico = new JComboBox<>(listaGraficos);

        Object[] estruturaFormulario = {

                "Eixo Horizontal:", txtEixoHorizontal,
                "Eixo Vertical:", txtEixoVertical,
                "Variavel:", campoVariavel,
                "Grafico:", campoGrafico,
                "Classe:", txtClasse

        };

        int opcao = JOptionPane.showConfirmDialog(null, estruturaFormulario, "Novo Dado", JOptionPane.OK_CANCEL_OPTION);

        if (opcao == JOptionPane.OK_OPTION) {
            return new Object[]{

                    txtEixoHorizontal.getText(),
                    txtEixoVertical.getText(),
                    campoVariavel.getSelectedItem(),
                    campoGrafico.getSelectedItem(),
                    txtClasse.getText()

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
        return tabelaDados.getSelectedRow();
    }

}
