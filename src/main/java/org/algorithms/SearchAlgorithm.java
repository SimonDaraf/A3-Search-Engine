package org.algorithms;

import org.models.SearchResult;
import org.models.database.Page;
import org.services.dataset.DatasetParser;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.HashMap;
import java.util.PriorityQueue;

@Service("SearchAlgorithm")
public class SearchAlgorithm {
  private DatasetParser datasetParser;

  public SearchAlgorithm(@Qualifier("DataParser") DatasetParser dataParser) {
    this.datasetParser = dataParser;
  }

  /**
   * Queries a search result. The query will be separated using a space delimiter.
   */
  public PriorityQueue<SearchResult> queryResult(String query) {
    String[] words = query.split(" ");
    HashMap<String, SearchResult> results = new HashMap<>();

    for (String word : words) {
      // Convert to id.
      int wordId = datasetParser.convertToInt(word);

      for (Page page : datasetParser.pages()) {
        // Initialize a new search result.
        if (!results.containsKey(page.url())) {
          results.put(page.url(), new SearchResult(page.url()));
        }

        // Access result and increment by word frequency for page.
        SearchResult res = results.get(page.url());
        res.incrementWordFrequency(page.wordOccurrences(wordId));

        int pos = page.positionOf(wordId);
        res.incrementRawDocumentLocationScore(pos == -1 ? 10000 : pos + 1); // Plus one to avoid zero values.
      }
    }

    // Normalize values.
    normalize(results.values());

    // utilize a priority queue with reverse order to act as a max heap.
    PriorityQueue<SearchResult> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
    maxHeap.addAll(results.values()); // Add all values from results to max heap.
    return maxHeap;
  }

  private void normalize(Iterable<SearchResult> results) {
    double maxWordFrequency = 0.00001; // Avoid division with 0.
    double minLocationScore = Double.MAX_VALUE;

    // Set min and max values.
    for (SearchResult res : results) {
      if (res.wordFrequency() > maxWordFrequency)
        maxWordFrequency = res.wordFrequency();

      if (res.getRawDocumentLocationScore() < minLocationScore)
        minLocationScore = res.getRawDocumentLocationScore();
    }

    // Now we can normalize all scores.
    for (SearchResult res : results) {
      // word frequency sees higher values as better.
      res.setWordFrequencyScore(res.wordFrequency() / maxWordFrequency);

      res.setDocumentLocationScore(minLocationScore / Math.max(res.getRawDocumentLocationScore(), 0.00001));
    }
  }
}
