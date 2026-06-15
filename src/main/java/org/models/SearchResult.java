package org.models;

import org.json.JSONObject;

public class SearchResult implements Comparable<SearchResult>, Json {
  private String url;
  private double wordFrequency;
  private double wordFrequencyScore;
  private double rawDocumentLocationScore;
  private double documentLocationScore;

  public SearchResult(String url) {
    this.url = url;
    wordFrequency = 0;
    wordFrequencyScore = 0;
    rawDocumentLocationScore = 0;
    documentLocationScore = 0;
  }

  public void incrementWordFrequency(int occurrences) {
    this.wordFrequency += occurrences;
  }

  public double wordFrequency() {
    return wordFrequency;
  }

  public void setWordFrequencyScore(double score) {
    this.wordFrequencyScore = score;
  }

  public double getWordFrequencyScore() {
    return wordFrequencyScore;
  }

  public double getDocumentLocationScore() {
    return documentLocationScore;
  }

  public void setDocumentLocationScore(double documentLocationScore) {
    this.documentLocationScore = documentLocationScore;
  }

  public double getRawDocumentLocationScore() {
    return rawDocumentLocationScore;
  }

  public void incrementRawDocumentLocationScore(double rawDocumentLocationScore) {
    this.rawDocumentLocationScore += rawDocumentLocationScore;
  }

  public double score() {
    return wordFrequencyScore + 0.8 * documentLocationScore;
  }

  public String url() {
    return url;
  }

  @Override
  public int compareTo(SearchResult o) {
    return Double.compare(score(), o.score());
  }

  @Override
  public Object toJsonObject() {
    JSONObject obj = new JSONObject();
    obj.put("url", url);
    obj.put("score", score());
    obj.put("wordFrequency", getWordFrequencyScore());
    obj.put("documentLocation", getDocumentLocationScore());
    return obj;
  }

  public static SearchResult fromJson(JSONObject object) {
    String url = object.getString("url");
    SearchResult res = new SearchResult(url);
    res.setWordFrequencyScore(object.getDouble("wordFrequency"));
    res.setDocumentLocationScore(object.getDouble("documentLocation"));
    return res;
  }
}
