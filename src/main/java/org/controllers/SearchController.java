package org.controllers;

import org.algorithms.SearchAlgorithm;
import org.json.JSONArray;
import org.models.SearchResult;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.PriorityQueue;

@RequestMapping("api")
@RestController
public class SearchController {
  private SearchAlgorithm searchAlgorithm;

  public SearchController(@Qualifier("SearchAlgorithm") SearchAlgorithm searchAlgorithm) {
    this.searchAlgorithm = searchAlgorithm;
  }

  @GetMapping(value = "/query", produces = "application/json")
  public String Query(@RequestParam String query) {
    PriorityQueue<SearchResult> searchResults = searchAlgorithm.queryResult(query);

    // 5 as limit to show.
    JSONArray array = new JSONArray();
    for (int i = 0; i < 5; i++) {
      if (searchResults.isEmpty()) break;
      // Poll will adhere to priority condition.
      array.put(i, searchResults.poll().toJsonObject());
    }
    return array.toString();
  }
}
