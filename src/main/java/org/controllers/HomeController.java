package org.controllers;

import jakarta.servlet.http.HttpServletRequest;
import org.json.JSONArray;
import org.models.SearchResult;
import org.models.http.HttpFetchResult;
import org.services.HttpClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.servlet.view.RedirectView;

import java.util.ArrayList;
import java.util.List;

@Controller
public class HomeController {
  @Value("${app.api.url}")
  private String apiUrl;

  @GetMapping("/")
  public String home(@RequestParam(required = false) String query,
                     HttpServletRequest request, Model model) {
    request.getSession(true);

    if (model.containsAttribute("data")
            && model.getAttribute("data") != null
            && model.getAttribute("data") instanceof HttpFetchResult<?> res) {
      if (res.isError()) {
        model.addAttribute("data", null);
        model.addAttribute("error", res.message());
      } else {
        // If all is good replace data with object value.
        model.addAttribute("data", res.object());
      }
    }

    model.addAttribute("query", query);

    model.addAttribute("pageFragment", "views/home");
    return "index";
  }

  @PostMapping("/")
  public RedirectView postHome(@RequestParam String query, RedirectAttributes attrs) {
    attrs.addAttribute("query", query);
    attrs.addFlashAttribute("data", getSearchResults(query));
    return new RedirectView("/");
  }

  private HttpFetchResult<List<SearchResult>> getSearchResults(String query) {
    if (query.isEmpty())
      return new HttpFetchResult<>(null, true, "Please enter a valid search query.");

    try (HttpClient client = new HttpClient()) {
      String parameter = "?query=" + query.replace(" ", "+");
      JSONArray array = client.fetchJsonArray(apiUrl + "/query" + parameter);
      ArrayList<SearchResult> results = new ArrayList<>();

      for (int i = 0; i < array.length(); i++) {
        results.add(SearchResult.fromJson(array.getJSONObject(i)));
      }

      return new HttpFetchResult<>(results, false, "");
    } catch (Exception e) {
      System.out.println(e.getMessage());
      return new HttpFetchResult<>(null, true, "An error occurred when fetching results.");
    }
  }
}
