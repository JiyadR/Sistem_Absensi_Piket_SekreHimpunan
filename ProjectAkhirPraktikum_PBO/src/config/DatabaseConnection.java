package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static Connection conn;
    private DatabaseConnection() {}

    public static Connection getConnection() {
        if (conn == null) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                conn = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/db_piket",
                        "root",
                        ""
                );

                System.out.println("Koneksi database berhasil!");

            } catch (ClassNotFoundException | SQLException e) {
                System.out.println("Koneksi database gagal: " + e.getMessage());
            }
        }
        return conn;
    }
}
