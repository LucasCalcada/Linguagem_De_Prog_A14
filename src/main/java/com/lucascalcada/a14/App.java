package com.lucascalcada.a14;

import java.sql.SQLException;

public class App {
  public static void main(String[] args) {
    System.out.println("Hello World!");

    try {
      InitDb.InitializeDatabase();
    } catch (SQLException e) {
      throw new RuntimeException(e);
    }
  }
}
