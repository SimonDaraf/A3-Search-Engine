package org.services.dataset;

import org.models.database.Page;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service("DataParser")
public class DatasetParser {
  private HashMap<String, Integer> wordToId;
  private List<Page> pages;
  private String datasetPath;

  public DatasetParser(@Value("${dataset.path}") String datasetPath) {
    this.wordToId = new HashMap<>();
    this.pages = new ArrayList<>();
    this.datasetPath = datasetPath;
    try {
      parse();
    }
    catch (FileNotFoundException e) {
      System.out.print("Failed to parse dataset, error: " + e.getMessage());
    }
  }

  /**
   * Converts the word to a number representation.
   */
  public int convertToInt(String word) {
    if (!wordToId.containsKey(word)) {
      int id = wordToId.size();
      wordToId.put(word, id);
    }

    return wordToId.get(word);
  }

  public Iterable<Page> pages() {
    return pages;
  }

  private void parse() throws FileNotFoundException {
    Set<File> gameArticles = getFilesFromDirectory(datasetPath + "/Games");
    Set<File> programmingArticles = getFilesFromDirectory(datasetPath + "/Programming");

    for (File gA : gameArticles)
      parseFile(gA, datasetPath + "/Games/");

    for (File pA : programmingArticles)
      parseFile(pA, datasetPath + "/Programming/");
  }

  private Set<File> getFilesFromDirectory(String directory) {
    return Stream.of(Objects.requireNonNull(new File(directory).listFiles()))
            .filter(file -> !file.isDirectory())
            .collect(Collectors.toSet());
  }

  private void parseFile(File file, String path) throws FileNotFoundException {
    List<List<String>> words = CsvParser.parse(path + file.getName(), " ");

    // Create new page, parsing a pseudo url that matches links.
    Page page = new Page("wiki/" + file.getName());

    // Parser returns a list representing each line.
    for (List<String> lines : words) {
      int pos = 0;
      for (String word : lines) {
        int id = convertToInt(word);
        page.addWord(id, pos);
        pos++;
      }
    }

    pages.add(page);
  }
}
