package com.sistema.sistemalni.frontend.view;

import javax.swing.*;
import java.awt.*;

public class MainVIew extends JFrame {

    private JTabbedPane abas;

    public MainVIew() {

        initComponents();
        configurarJanela();

    }

    private void initComponents() {
        setTitle("Sistema LNI");
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        abas = new JTabbedPane();
        add(abas);

    }

    private void configurarJanela() {
        setVisible(true);
    }

    public void adiconarAbas(String titulo, JPanel aba) {

        abas.add(titulo, aba);

    }

}
