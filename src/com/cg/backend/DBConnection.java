package com.cg.backend;
import java.sql.*;

public class DBConnection {
	static final String URL = "jdbc:mysql://localhost:3306/jdbc_db2";
    static final String USER = "root";
    static final String PASS = "AjayKumar";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);

    }
}
