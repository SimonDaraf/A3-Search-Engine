package org.services.dataset;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CsvParser {
  public static List<List<String>> parse(String path, String delimiter) throws FileNotFoundException {
    List<List<String>> values = new ArrayList<>();
    try (Scanner scanner = new Scanner(new File(path))) {
      while (scanner.hasNextLine()) {
        values.add(fromLine(scanner.nextLine(), delimiter));
      }
    }

    return values;
  }

  private static List<String> fromLine(String line, String delimiter) {
    List<String> values = new ArrayList<>();
    try (Scanner rowScanner = new Scanner(line)) {
      rowScanner.useDelimiter(delimiter);
      while (rowScanner.hasNext()) {
        values.add(rowScanner.next().replace("\"", ""));
      }
    }
    return values;
  }

}
