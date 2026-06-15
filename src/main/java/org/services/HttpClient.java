package org.services;

import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.Closeable;
import java.io.IOException;

public class HttpClient implements Closeable {
  private final CloseableHttpClient httpClient;

  public HttpClient() {
    httpClient = HttpClients.createDefault();
  }

  public JSONArray fetchJsonArray(String url) throws IOException {
    HttpGet request = new HttpGet(url);

    try (CloseableHttpResponse response = httpClient.execute(request)) {
      String json = EntityUtils.toString(response.getEntity());
      return new JSONArray(json);
    }
  }

  public JSONObject fetchJSONObject(String url) throws IOException {
    HttpGet request = new HttpGet(url);

    try (CloseableHttpResponse response = httpClient.execute(request)) {
      String json = EntityUtils.toString(response.getEntity());
      return new JSONObject(json);
    }
  }

  @Override
  public void close() throws IOException {
    httpClient.close();
  }
}
