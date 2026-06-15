package org.models.database;

import java.util.HashMap;
import java.util.stream.IntStream;

public class Page {
  private String url;
  private HashMap<Integer, Word> words;

  public Page(String url) {
    this.url = url;
    words = new HashMap<>();
  }

  public String url() {
    return url;
  }

  public void addWord(int word, int pos) {
    // Just increase count by one.
    // We can skip pos because if it exists that position will be earlier.
    if (words.containsKey(word)) {
      Word w = words.get(word);
      w.occurrences = w.occurrences + 1;
      return;
    }

    Word w = new Word();
    w.occurrences = 1;
    w.position = pos;
    words.put(word, w);
  }

  public int wordOccurrences(int word) {
    if (words.containsKey(word))
      return words.get(word).occurrences;
    return 0;
  }

  public Iterable<Integer> wordOccurrences() {
    IntStream stream = words.values().stream().mapToInt(w -> w.occurrences);
    return stream::iterator; // Just return the iterator.
  }

  /**
   * Returns the first recorded position of the word. Will return -1 if a word is not in the page.
   */
  public int positionOf(int word) {
    if (!words.containsKey(word))
      return -1;
    return words.get(word).position;
  }
}
