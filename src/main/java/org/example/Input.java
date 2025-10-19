package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Input {

  /**
   * WHERE指定無しの全件取得
   *
   * @param path ファイルパス
   * @return Item結果のリスト
   * @throws SQLException SQLエラー
   */
  public List<Item> fetchAllItems(String path) throws SQLException {
    List<Item> items = new ArrayList<>();

    String sql = "SELECT * FROM read_csv('" + path.replace("'", "''") + "')";

    try (Connection conn = DriverManager.getConnection("jdbc:duckdb:");
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql)) {
      while (rs.next()) {
        long id = rs.getLong(1);
        String name = rs.getString(2);
        long age = rs.getLong(3);

        items.add(new Item(id, name, age));
      }
    }

    return items;
  }

  public List<Item> fetchItemsByCondition(String path) throws SQLException {
    List<Item> items = new ArrayList<>();

    String sql =
        String.format(
            "SELECT * FROM read_csv('%s', header=false) WHERE CAST(column0 AS VARCHAR) LIKE '2%%'",
            path.replace("'", "''"));

    try (Connection conn = DriverManager.getConnection("jdbc:duckdb:");
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql)) {
      while (rs.next()) {
        long id = rs.getLong(1);
        String name = rs.getString(2);
        long age = rs.getLong(3);

        items.add(new Item(id, name, age));
      }
    }

    return items;
  }

  public List<Item> fetchItemsByConditionAndJava(String path) throws SQLException {
    final String sql =
        """
        SELECT *
        FROM read_csv('%s', header=false)
        WHERE CAST(column0 AS VARCHAR) LIKE '2%%'
        """
            .formatted(path.replace("'", "''"));

    try (var conn = DriverManager.getConnection("jdbc:duckdb:");
        var stmt = conn.createStatement();
        var rs = stmt.executeQuery(sql)) {

      var items = new ArrayList<Item>();
      while (rs.next()) {
        var id = rs.getLong(1);
        var name = rs.getString(2);
        var age = rs.getLong(3);
        items.add(new Item(id, name, age));
      }
      return items;
    }
  }

  public List<Item> fetchItemsByNewLine(String path) throws SQLException {
    List<Item> items = new ArrayList<>();

    String sql =
        String.format(
            "SELECT * FROM read_csv('%s', header=false) WHERE CAST(column0 AS VARCHAR) LIKE '2%%'",
            path.replace("'", "''"));

    try (Connection conn = DriverManager.getConnection("jdbc:duckdb:");
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql)) {
      while (rs.next()) {
        long id = rs.getLong(1);
        String name = rs.getString(2);
        long age = rs.getLong(3);

        items.add(new Item(id, name, age));
      }
    }

    return items;
  }
}
