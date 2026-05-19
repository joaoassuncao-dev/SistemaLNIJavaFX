package com.sistema.sistemalni;

import com.sistema.sistemalni.frontend.ChartApplication;
import com.sun.tools.javac.Main;
import javafx.application.Application;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.sql.*;
import java.util.logging.Logger;

@Slf4j
@SpringBootApplication
public class SistemaLniApplication {

    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {

        String url = "jdbc:db2://desenvol3.uem.br:50000/desenvol:currentSchema=PLD;";
        String user = "db2bnd";
        String password = "ibmdb2";

        String sql = "SELECT VIEWNAME FROM SYSCAT.VIEWS WHERE VIEWSCHEMA = ?";

        try (Connection con = DriverManager.getConnection(url, user, password); PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, "PLD");
            ResultSet rs = pstmt.executeQuery();

            System.out.println("Conexão com DB2 estabelecida com sucesso!");

            while (rs.next()) {
                System.out.println(" - " + rs.getString("VIEWNAME"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        Application.launch(ChartApplication.class, args);

//        ConfigurableApplicationContext context =
//                SpringApplication.run(SistemaLniApplication.class, args);
//
//        System.setProperty("java.awt.headless", "false");
//
//        SwingUtilities.invokeLater(() -> {
//
//        });
//
//        EventQueue.invokeLater(() -> {
//
//
//        });

    }
}
