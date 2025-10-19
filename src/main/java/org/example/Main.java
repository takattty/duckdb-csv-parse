package org.example;

import java.sql.*;

public class Main {
  public static void main(String[] args) throws SQLException {
    Connection conn = DriverManager.getConnection("jdbc:duckdb:");

    Statement stmt = conn.createStatement();

    try (var rs =
        stmt.executeQuery("SELECT * FROM read_csv('./src/main/resources/csv/input.csv')")) {
      while (rs.next()) {
        System.out.print(rs.getObject(1) + ", ");
        System.out.print(rs.getObject(2) + ", ");
        System.out.println(rs.getObject(3));
      }
    }
    stmt.close();
  }
}
