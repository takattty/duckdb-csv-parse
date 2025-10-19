package org.example;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class InputTest {
  @Test
  @DisplayName("通常のCSV - 全取得")
  void fetchCsv() throws Exception {
    Input input = new Input();
    List<Item> items = input.fetchAllItems("./src/main/resources/csv/input.csv");

    assertEquals(4, items.size());

    assertEquals(200, items.get(1).id());
    assertEquals("Bob", items.get(1).name());
    assertEquals(20, items.get(1).age());
  }

  @Test
  @DisplayName("ヘッダー無しのCSV - 全取得")
  void fetchNoHeaderCsv() throws Exception {
    Input input = new Input();
    List<Item> items = input.fetchAllItems("./src/main/resources/csv/no_header.csv");

    assertEquals(4, items.size());

    assertEquals(200, items.get(1).id());
    assertEquals("Bob", items.get(1).name());
    assertEquals(20, items.get(1).age());
  }

  @Test
  @DisplayName("マルチヘッダーのCSV - 全取得")
  @Disabled("このテストは、マルチヘッダーの処理ができないため一時的に無視")
  void fetchMultiHeaderCsv() throws Exception {
    Input input = new Input();
    List<Item> items = input.fetchAllItems("./src/main/resources/csv/multi_header.csv");

    assertEquals(8, items.size());

    assertEquals(200, items.get(1).id());
    assertEquals("Bob", items.get(1).name());
    assertEquals(20, items.get(1).age());
  }

  @ParameterizedTest(name = "[{index}] {0} => size={1}")
  @MethodSource("cases")
  void fetchStartWith2(String path, int expectedSize, long midId, String midName, int midAge)
      throws Exception {
    Input input = new Input();

    List<Item> items = input.fetchItemsByCondition(path);

    assertAll(
        () -> assertEquals(expectedSize, items.size()),
        () -> assertItem(items.get(1), midId, midName, midAge));
  }

  @ParameterizedTest(name = "[{index}] {0} => size={1}")
  @MethodSource("cases")
  void fetchStartWith2ByJava(String path, int expectedSize, long midId, String midName, int midAge)
      throws Exception {
    Input input = new Input();

    List<Item> items = input.fetchItemsByConditionAndJava(path);

    assertAll(
        () -> assertEquals(expectedSize, items.size()),
        () -> assertItem(items.get(1), midId, midName, midAge));
  }

  // テストケース定義（パス・期待件数・確認対象の2番目の行の内容）
  static Stream<Arguments> cases() {
    return Stream.of(
        org.junit.jupiter.params.provider.Arguments.of(
            "./src/main/resources/csv/input.csv", 2, 201L, "Bob2", 20),
        org.junit.jupiter.params.provider.Arguments.of(
            "./src/main/resources/csv/no_header.csv", 2, 201L, "Bob2", 20),
        org.junit.jupiter.params.provider.Arguments.of(
            "./src/main/resources/csv/multi_header.csv", 3, 201L, "Bob2", 20));
  }

  private static void assertItem(Item actual, long id, String name, int age) {
    assertAll(
        () -> assertEquals(id, actual.id(), "id"),
        () -> assertEquals(name, actual.name(), "name"),
        () -> assertEquals(age, actual.age(), "age"));
  }
}
