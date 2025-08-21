package com.lucascalcada.a14;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.SQLException;

public class InitDb {
  public static void InitializeDatabase() throws SQLException {
    Connection conn = Database.getInstance().dbConnection;

    Statement stm = conn.createStatement();
    stm.execute("""
        CREATE TABLE IF NOT EXISTS users (
            id INTEGER AUTO_INCREMENT,
            name VARCHAR(255) NOT NULL,
            password VARCHAR(255) NOT NULL
            );
          """);

    stm.execute("""
        CREATE TABLE IF NOT EXISTS notas(
            id INTEGER AUTO_INCREMENT,
            userId INTEGER,
            subject VARCHAR(255) NOT NULL,
            nota DECIMAL
            );
          """);
  }
}
