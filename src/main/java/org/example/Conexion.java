package org.example;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {
    public static Connection conectar(){
        String ubicacionWallet = "";

        System.setProperty("oracle.net.tns_admin", ubicacionWallet);

        String jdbcurl = "jdbc:oracle:thin:";

        String userName = "";
        String password = "";
        try {
            Class.forName("oracle.jdbc.OracleDriver");
            return DriverManager.getConnection(jdbcurl, userName, password);
        } catch (Exception e) {
            System.out.println("Error: conexión no establecida.");
            e.printStackTrace();
            return null;
        }
    }
}
