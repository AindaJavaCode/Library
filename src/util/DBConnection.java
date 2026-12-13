package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String jdbcURL  = System.getenv("DB_URL");
    private static final String username = System.getenv("DB_USER");
    private static final String password = System.getenv("DB_PASSWORD");


    public static Connection getConnection(){
        try {
            return DriverManager.getConnection(jdbcURL, username, password);

        } catch (SQLException e){
            throw new RuntimeException("Database connection failed", e);
        }
    }





}
