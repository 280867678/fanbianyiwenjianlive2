package com.amazonaws.async;

public interface Callback<R> {
    void onError(Exception exception);

    void onResult(R r);
}
