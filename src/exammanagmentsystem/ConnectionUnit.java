/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exammanagmentsystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionUnit {
    public static Connection getCon() {
        String url = "jdbc:mysql://localhost:3306/quizmanagementsystem";
        String username = "root";
        String password = "";

        try {
            return DriverManager.getConnection(url, username, password);
        } catch (SQLException e) {
            return null;
        }
    }
}

