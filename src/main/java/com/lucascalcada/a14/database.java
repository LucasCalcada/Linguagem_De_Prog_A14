package com.lucascalcada.a14;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

class Database {
  public static Database Instance;
  public final Connection dbConnection;

  static {
    try {
      Class.forName("com.mysql.cj.jdbc.Driver");
    } catch (ClassNotFoundException e) {
      throw new RuntimeException(e);
    }
  }

  private Connection connect() throws SQLException {
    String address = "jdbc:mysql://localhost:3306";
    String params = "?user=user&password=userPass";
    return DriverManager.getConnection(address + "/a14" + params);
  }

  public Database() {
    try {
      this.dbConnection = connect();
    } catch (SQLException e) {
      throw new RuntimeException(e);
    }
  }

  public static Database getInstance() {
    if (Instance == null) {
      Instance = new Database();
    }
    return Instance;
  }
}
