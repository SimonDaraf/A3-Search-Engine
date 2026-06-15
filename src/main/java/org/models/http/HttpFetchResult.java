package org.models.http;

public class HttpFetchResult<T> {
  private final T object;
  private final boolean isError;
  private final String message;

  public HttpFetchResult(T object, boolean isError, String message) {
    this.object = object;
    this.isError = isError;
    this.message = message;
  }

  public T object() {
    return object;
  }

  public boolean isError() {
    return isError;
  }

  public String message() {
    return message;
  }
}
